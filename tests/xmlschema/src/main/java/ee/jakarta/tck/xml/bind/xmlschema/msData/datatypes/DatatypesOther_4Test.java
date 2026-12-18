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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/jaxb}.
 */
public class DatatypesOther_4Test extends MultiSchemaTestSupport {

    public DatatypesOther_4Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType list of short
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short009_2192() throws Exception {
        checkSignature("short009.xsd");
    }

    /**
     * Legacy test case: short009_2192.v
     */
    @Test
    @Tag("positive")
    public void short009_2192_document() throws Exception {
        validDocument("short009.xsd", "short009.xml", "short009_2192-short009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short009_2192_validationCheck() throws Exception {
        validationCheck("short009.xsd", "short009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string001_1851() throws Exception {
        checkSignature("string.xsd");
    }

    /**
     * Legacy test case: string001_1851.v
     */
    @Test
    @Tag("positive")
    public void string001_1851_document() throws Exception {
        validDocument("string.xsd", "string001.xml", "string001_1851-string001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string001_1851_validationCheck() throws Exception {
        validationCheck("string.xsd", "string001.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=a_?&gt;
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string002_1852() throws Exception {
        checkSignature("string.xsd");
    }

    /**
     * Legacy test case: string002_1852.v
     */
    @Test
    @Tag("positive")
    public void string002_1852_document() throws Exception {
        validDocument("string.xsd", "string002.xml", "string002_1852-string002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string002_1852_validationCheck() throws Exception {
        validationCheck("string.xsd", "string002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=!$%%*))*(
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string003_1853() throws Exception {
        checkSignature("string.xsd");
    }

    /**
     * Legacy test case: string003_1853.v
     */
    @Test
    @Tag("positive")
    public void string003_1853_document() throws Exception {
        validDocument("string.xsd", "string003.xml", "string003_1853-string003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string003_1853_validationCheck() throws Exception {
        validationCheck("string.xsd", "string003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=sdflhksdgh;let vm'peoaivm'weiv'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string004_1854() throws Exception {
        checkSignature("string.xsd");
    }

    /**
     * Legacy test case: string004_1854.v
     */
    @Test
    @Tag("positive")
    public void string004_1854_document() throws Exception {
        validDocument("string.xsd", "string004.xml", "string004_1854-string004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string004_1854_validationCheck() throws Exception {
        validationCheck("string.xsd", "string004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=#x20 | #xD | #xA | [a-zA-Z0-9] | [-'()+,./:=?;!*#&#64;$_%]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string005_1855() throws Exception {
        checkSignature("string.xsd");
    }

    /**
     * Legacy test case: string005_1855.v
     */
    @Test
    @Tag("positive")
    public void string005_1855_document() throws Exception {
        validDocument("string.xsd", "string005.xml", "string005_1855-string005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string005_1855_validationCheck() throws Exception {
        validationCheck("string.xsd", "string005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=BaseChar ::= [#x0041-#x005A] | [#x0061-#x007A] | [#x00C0-#x00D6] |
     * [#x00D8-#x00F6] | [#x00F8-#x00FF] | [#x0100-#x0131] | [#x0134-#x013E] | [#x0141-#x0148] | [#x014A-#x017E] |
     * [#x0180-#x01C3] | [#x01CD-#x01F0] | [#x01F4-#x01F5] | [#x01FA-#x0217] | [#x0250-#x02A8] | [#x02BB-#x02C1] | #x0386
     * | [#x0388-#x038A] | #x038C | [#x038E-#x03A1] | [#x03A3-#x03CE] | [#x03D0-#x03D6] | #x03DA | #x03DC | #x03DE |
     * #x03E0 | [#x03E2-#x03F3] | [#x0401-#x040C] | [#x040E-#x044F] | [#x0451-#x045C] | [#x045E-#x0481] | [#x0490-#x04C4]
     * | [#x04C7-#x04C8] | [#x04CB-#x04CC] | [#x04D0-#x04EB] | [#x04EE-#x04F5] | [#x04F8-#x04F9] | [#x0531-#x0556] |
     * #x0559 | [#x0561-#x0586] | [#x05D0-#x05EA] | [#x05F0-#x05F2] | [#x0621-#x063A] | [#x0641-#x064A] | [#x0671-#x06B7]
     * | [#x06BA-#x06BE] | [#x06C0-#x06CE] | [#x06D0-#x06D3] | #x06D5 | [#x06E5-#x06E6] | [#x0905-#x0939] | #x093D |
     * [#x0958-#x0961] | [#x0985-#x098C] | [#x098F-#x0990] | [#x0993-#x09A8] | [#x09AA-#x09B0] | #x09B2 | [#x09B6-#x09B9]
     * | [#x09DC-#x09DD] | [#x09DF-#x09E1] | [#x09F0-#x09F1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string006_1856() throws Exception {
        checkSignature("string.xsd");
    }

    /**
     * Legacy test case: string006_1856.v
     */
    @Test
    @Tag("positive")
    public void string006_1856_document() throws Exception {
        validDocument("string.xsd", "string006.xml", "string006_1856-string006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string006_1856_validationCheck() throws Exception {
        validationCheck("string.xsd", "string006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token001_2098() throws Exception {
        checkSignature("token.xsd");
    }

    /**
     * Legacy test case: token001_2098.v
     */
    @Test
    @Tag("positive")
    public void token001_2098_document() throws Exception {
        validDocument("token.xsd", "token001.xml", "token001_2098-token001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token001_2098_validationCheck() throws Exception {
        validationCheck("token.xsd", "token001.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=a b
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token002_2099() throws Exception {
        checkSignature("token.xsd");
    }

    /**
     * Legacy test case: token002_2099.v
     */
    @Test
    @Tag("positive")
    public void token002_2099_document() throws Exception {
        validDocument("token.xsd", "token002.xml", "token002_2099-token002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token002_2099_validationCheck() throws Exception {
        validationCheck("token.xsd", "token002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=a b
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token003_2100() throws Exception {
        checkSignature("token.xsd");
    }

    /**
     * Legacy test case: token003_2100.v
     */
    @Test
    @Tag("positive")
    public void token003_2100_document() throws Exception {
        validDocument("token.xsd", "token003.xml", "token003_2100-token003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token003_2100_validationCheck() throws Exception {
        validationCheck("token.xsd", "token003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=a b
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token004_2101() throws Exception {
        checkSignature("token.xsd");
    }

    /**
     * Legacy test case: token004_2101.v
     */
    @Test
    @Tag("positive")
    public void token004_2101_document() throws Exception {
        validDocument("token.xsd", "token004.xml", "token004_2101-token004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token004_2101_validationCheck() throws Exception {
        validationCheck("token.xsd", "token004.xml");
    }

    /**
     * TEST :Facet Schemas for string : minInclisive not allowed on union
     */
    @Test
    @Tag("negative")
    public void union_minInclisive_1019() {
        assertCompilationFails("union_minInclusive.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte001_2228() throws Exception {
        checkSignature("unsignedByte.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte002_2229() throws Exception {
        checkSignature("unsignedByte.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte003_2230() throws Exception {
        checkSignature("unsignedByte.xsd");
    }

    /**
     * Legacy test case: unsignedByte003_2230.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte003_2230_document() throws Exception {
        validDocument("unsignedByte.xsd", "unsignedByte003.xml", "unsignedbyte003_2230-unsignedByte003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte003_2230_validationCheck() throws Exception {
        validationCheck("unsignedByte.xsd", "unsignedByte003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte004_2231() throws Exception {
        checkSignature("unsignedByte.xsd");
    }

    /**
     * Legacy test case: unsignedByte004_2231.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte004_2231_document() throws Exception {
        validDocument("unsignedByte.xsd", "unsignedByte004.xml", "unsignedbyte004_2231-unsignedByte004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte004_2231_validationCheck() throws Exception {
        validationCheck("unsignedByte.xsd", "unsignedByte004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=255
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte005_2232() throws Exception {
        checkSignature("unsignedByte.xsd");
    }

    /**
     * Legacy test case: unsignedByte005_2232.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte005_2232_document() throws Exception {
        validDocument("unsignedByte.xsd", "unsignedByte005.xml", "unsignedbyte005_2232-unsignedByte005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte005_2232_validationCheck() throws Exception {
        validationCheck("unsignedByte.xsd", "unsignedByte005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=256
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte006_2233() throws Exception {
        checkSignature("unsignedByte.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType list of unsignedByte
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte007_2234() throws Exception {
        checkSignature("unsignedByte007.xsd");
    }

    /**
     * Legacy test case: unsignedByte007_2234.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte007_2234_document() throws Exception {
        validDocument("unsignedByte007.xsd", "unsignedByte007.xml", "unsignedbyte007_2234-unsignedByte007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte007_2234_validationCheck() throws Exception {
        validationCheck("unsignedByte007.xsd", "unsignedByte007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt001_2214() throws Exception {
        checkSignature("unsignedInt.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt002_2215() throws Exception {
        checkSignature("unsignedInt.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt003_2216() throws Exception {
        checkSignature("unsignedInt.xsd");
    }

    /**
     * Legacy test case: unsignedInt003_2216.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt003_2216_document() throws Exception {
        validDocument("unsignedInt.xsd", "unsignedInt003.xml", "unsignedint003_2216-unsignedInt003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt003_2216_validationCheck() throws Exception {
        validationCheck("unsignedInt.xsd", "unsignedInt003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt004_2217() throws Exception {
        checkSignature("unsignedInt.xsd");
    }

    /**
     * Legacy test case: unsignedInt004_2217.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt004_2217_document() throws Exception {
        validDocument("unsignedInt.xsd", "unsignedInt004.xml", "unsignedint004_2217-unsignedInt004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt004_2217_validationCheck() throws Exception {
        validationCheck("unsignedInt.xsd", "unsignedInt004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=4294967295
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt005_2218() throws Exception {
        checkSignature("unsignedInt.xsd");
    }

    /**
     * Legacy test case: unsignedInt005_2218.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt005_2218_document() throws Exception {
        validDocument("unsignedInt.xsd", "unsignedInt005.xml", "unsignedint005_2218-unsignedInt005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt005_2218_validationCheck() throws Exception {
        validationCheck("unsignedInt.xsd", "unsignedInt005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=4294967296
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt006_2219() throws Exception {
        checkSignature("unsignedInt.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType list of unsignedInt
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt007_2220() throws Exception {
        checkSignature("unsignedInt007.xsd");
    }

    /**
     * Legacy test case: unsignedInt007_2220.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt007_2220_document() throws Exception {
        validDocument("unsignedInt007.xsd", "unsignedInt007.xml", "unsignedint007_2220-unsignedInt007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt007_2220_validationCheck() throws Exception {
        validationCheck("unsignedInt007.xsd", "unsignedInt007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong001_2207() throws Exception {
        checkSignature("unsignedLong.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong002_2208() throws Exception {
        checkSignature("unsignedLong.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong003_2209() throws Exception {
        checkSignature("unsignedLong.xsd");
    }

    /**
     * Legacy test case: unsignedLong003_2209.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong003_2209_document() throws Exception {
        validDocument("unsignedLong.xsd", "unsignedLong003.xml", "unsignedlong003_2209-unsignedLong003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong003_2209_validationCheck() throws Exception {
        validationCheck("unsignedLong.xsd", "unsignedLong003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong004_2210() throws Exception {
        checkSignature("unsignedLong.xsd");
    }

    /**
     * Legacy test case: unsignedLong004_2210.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong004_2210_document() throws Exception {
        validDocument("unsignedLong.xsd", "unsignedLong004.xml", "unsignedlong004_2210-unsignedLong004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong004_2210_validationCheck() throws Exception {
        validationCheck("unsignedLong.xsd", "unsignedLong004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=18446744073709551615
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong005_2211() throws Exception {
        checkSignature("unsignedLong.xsd");
    }

    /**
     * Legacy test case: unsignedLong005_2211.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong005_2211_document() throws Exception {
        validDocument("unsignedLong.xsd", "unsignedLong005.xml", "unsignedlong005_2211-unsignedLong005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong005_2211_validationCheck() throws Exception {
        validationCheck("unsignedLong.xsd", "unsignedLong005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=18446744073709551616
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong006_2212() throws Exception {
        checkSignature("unsignedLong.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType list of unsignedLong
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong007_2213() throws Exception {
        checkSignature("unsignedLong007.xsd");
    }

    /**
     * Legacy test case: unsignedLong007_2213.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong007_2213_document() throws Exception {
        validDocument("unsignedLong007.xsd", "unsignedLong007.xml", "unsignedlong007_2213-unsignedLong007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong007_2213_validationCheck() throws Exception {
        validationCheck("unsignedLong007.xsd", "unsignedLong007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort001_2221() throws Exception {
        checkSignature("unsignedShort.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort002_2222() throws Exception {
        checkSignature("unsignedShort.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort003_2223() throws Exception {
        checkSignature("unsignedShort.xsd");
    }

    /**
     * Legacy test case: unsignedShort003_2223.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort003_2223_document() throws Exception {
        validDocument("unsignedShort.xsd", "unsignedShort003.xml", "unsignedshort003_2223-unsignedShort003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort003_2223_validationCheck() throws Exception {
        validationCheck("unsignedShort.xsd", "unsignedShort003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort004_2224() throws Exception {
        checkSignature("unsignedShort.xsd");
    }

    /**
     * Legacy test case: unsignedShort004_2224.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort004_2224_document() throws Exception {
        validDocument("unsignedShort.xsd", "unsignedShort004.xml", "unsignedshort004_2224-unsignedShort004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort004_2224_validationCheck() throws Exception {
        validationCheck("unsignedShort.xsd", "unsignedShort004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=65535
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort005_2225() throws Exception {
        checkSignature("unsignedShort.xsd");
    }

    /**
     * Legacy test case: unsignedShort005_2225.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort005_2225_document() throws Exception {
        validDocument("unsignedShort.xsd", "unsignedShort005.xml", "unsignedshort005_2225-unsignedShort005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort005_2225_validationCheck() throws Exception {
        validationCheck("unsignedShort.xsd", "unsignedShort005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=65536
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort006_2226() throws Exception {
        checkSignature("unsignedShort.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType list of unsignedShort
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort007_2227() throws Exception {
        checkSignature("unsignedShort007.xsd");
    }

    /**
     * Legacy test case: unsignedShort007_2227.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort007_2227_document() throws Exception {
        validDocument("unsignedShort007.xsd", "unsignedShort007.xml", "unsignedshort007_2227-unsignedShort007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort007_2227_validationCheck() throws Exception {
        validationCheck("unsignedShort007.xsd", "unsignedShort007.xml");
    }
}
