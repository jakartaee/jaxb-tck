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
public class PTest extends MultiSchemaTestSupport {

    public PTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : value of pattern is not a regular expression [ invalid ]
     */
    @Test
    @Tag("negative")
    public void p1() {
        assertCompilationFails("p1.xsd");
    }

    /**
     * TEST :branch : regex\restriction of a type that defined as emum {1,2,3}, pattern="[13]", XML has value=2 [ invalid
     * ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p10() throws Exception {
        checkSignature("p10.xsd");
    }

    /**
     * TEST :branch : regex\restriction of a type that defined as emum {1,2,3}, pattern="[13]", XML has value=3 [ valid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p11() throws Exception {
        checkSignature("p11.xsd");
    }

    /**
     * Legacy test case: p11.v
     */
    @Test
    @Tag("positive")
    public void p11_document() throws Exception {
        validDocument("p11.xsd", "p11.xml", "p11-p11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p11_validationCheck() throws Exception {
        validationCheck("p11.xsd", "p11.xml");
    }

    /**
     * TEST :branch :
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p12() throws Exception {
        checkSignature("p12.xsd");
    }

    /**
     * Legacy test case: p12.v
     */
    @Test
    @Tag("positive")
    public void p12_document() throws Exception {
        validDocument("p12.xsd", "p12.xml", "p12-p12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p12_validationCheck() throws Exception {
        validationCheck("p12.xsd", "p12.xml");
    }

    /**
     * TEST :branch : regex\pattern=123]+|[abc]+, value=abcaabbccabc [valid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p13() throws Exception {
        checkSignature("p13.xsd");
    }

    /**
     * Legacy test case: p13.v
     */
    @Test
    @Tag("positive")
    public void p13_document() throws Exception {
        validDocument("p13.xsd", "p13.xml", "p13-p13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p13_validationCheck() throws Exception {
        validationCheck("p13.xsd", "p13.xml");
    }

    /**
     * TEST :branch : regex\pattern=123]+|[abc]+, value=1a[invalid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p14() throws Exception {
        checkSignature("p14.xsd");
    }

    /**
     * TEST :branch : regex\pattern=123]+|[abc]+, value=a1[invalid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p15() throws Exception {
        checkSignature("p15.xsd");
    }

    /**
     * TEST :branch : two patterns in a simple type (1) "[abc]+" (2) "[123]+", should be same as [abc]+|[123]+,
     * value="112233123" [valid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p16() throws Exception {
        checkSignature("p16.xsd");
    }

    /**
     * Legacy test case: p16.v
     */
    @Test
    @Tag("positive")
    public void p16_document() throws Exception {
        validDocument("p16.xsd", "p16.xml", "p16-p16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p16_validationCheck() throws Exception {
        validationCheck("p16.xsd", "p16.xml");
    }

    /**
     * TEST :branch : two patterns in a simple type (1) "[abc]+" (2) "[123]+", should be same as [abc]+|[123]+,
     * value="abcaabbccabc" [valid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p17() throws Exception {
        checkSignature("p17.xsd");
    }

    /**
     * Legacy test case: p17.v
     */
    @Test
    @Tag("positive")
    public void p17_document() throws Exception {
        validDocument("p17.xsd", "p17.xml", "p17-p17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p17_validationCheck() throws Exception {
        validationCheck("p17.xsd", "p17.xml");
    }

    /**
     * TEST :branch : two patterns in a simple type (1) "[abc]+" (2) "[123]+", should be same as [abc]+|[123]+, value="1a"
     * [invalid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p18() throws Exception {
        checkSignature("p18.xsd");
    }

    /**
     * TEST :branch : two patterns in a simple type (1) "[abc]+" (2) "[123]+", should be same as [abc]+|[123]+, value="a1"
     * [invalid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p19() throws Exception {
        checkSignature("p19.xsd");
    }

    /**
     * TEST :branch : restriction of a type that defined as integer, pattern="abc" [ invalid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p2() throws Exception {
        checkSignature("p2.xsd");
    }

    /**
     * TEST :branch : restriction of two patterns in a simple type (1) "[abc]+" (2) "[123]+", should allow only the
     * intersection, value="a1" [invalid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p20() throws Exception {
        checkSignature("p20.xsd");
    }

    /**
     * Legacy test case: p20.v
     */
    @Test
    @Tag("positive")
    public void p20_document() throws Exception {
        validDocument("p20.xsd", "p20.xml", "p20-p20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p20_validationCheck() throws Exception {
        validationCheck("p20.xsd", "p20.xml");
    }

    /**
     * TEST :branch : restriction of two patterns in a simple type (1) "[abc]+" (2) "[123]+", should allow only the
     * intersection, value="a1" [invalid]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p21() throws Exception {
        checkSignature("p21.xsd");
    }

    /**
     * TEST :branch : restriction of a type that defined as integer, maxExclusive=10, pattern="[0-9]*", XML has value=9 [
     * valid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p3() throws Exception {
        checkSignature("p3.xsd");
    }

    /**
     * Legacy test case: p3.v
     */
    @Test
    @Tag("positive")
    public void p3_document() throws Exception {
        validDocument("p3.xsd", "p3.xml", "p3-p3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p3_validationCheck() throws Exception {
        validationCheck("p3.xsd", "p3.xml");
    }

    /**
     * TEST :branch : restriction of a type that defined as integer, maxExclusive=10, pattern="[0-9]*", XML has value=10 [
     * invalid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p4() throws Exception {
        checkSignature("p4.xsd");
    }

    /**
     * TEST :branch : restriction of a type that defined as integer, maxExclusive=10, pattern="[0-9]*", XML has value=0 [
     * valid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p5() throws Exception {
        checkSignature("p5.xsd");
    }

    /**
     * Legacy test case: p5.v
     */
    @Test
    @Tag("positive")
    public void p5_document() throws Exception {
        validDocument("p5.xsd", "p5.xml", "p5-p5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p5_validationCheck() throws Exception {
        validationCheck("p5.xsd", "p5.xml");
    }

    /**
     * TEST :branch : regex\restriction of a type that defined as integer, maxExclusive=10, pattern="\-[0-9]*", XML has
     * value=-1 [ valid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p6() throws Exception {
        checkSignature("p6.xsd");
    }

    /**
     * Legacy test case: p6.v
     */
    @Test
    @Tag("positive")
    public void p6_document() throws Exception {
        validDocument("p6.xsd", "p6.xml", "p6-p6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p6_validationCheck() throws Exception {
        validationCheck("p6.xsd", "p6.xml");
    }

    /**
     * TEST :branch : regex\restriction of a type that defined as integer, minInclusive=-9, pattern="\-[0-9]*", XML has
     * value=-10 [ invalid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p7() throws Exception {
        checkSignature("p7.xsd");
    }

    /**
     * TEST :branch : restriction of a type that defined as integer, minInclusive=-9, pattern="\-[0-9]*", XML has value=-9
     * [ valid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p8() throws Exception {
        checkSignature("p8.xsd");
    }

    /**
     * Legacy test case: p8.v
     */
    @Test
    @Tag("positive")
    public void p8_document() throws Exception {
        validDocument("p8.xsd", "p8.xml", "p8-p8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p8_validationCheck() throws Exception {
        validationCheck("p8.xsd", "p8.xml");
    }

    /**
     * TEST :branch : regex\restriction of a type that defined as emum {1,2,3}, pattern="[13]", XML has value=1 [ valid ]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void p9() throws Exception {
        checkSignature("p9.xsd");
    }

    /**
     * Legacy test case: p9.v
     */
    @Test
    @Tag("positive")
    public void p9_document() throws Exception {
        validDocument("p9.xsd", "p9.xml", "p9-p9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void p9_validationCheck() throws Exception {
        validationCheck("p9.xsd", "p9.xml");
    }
}
