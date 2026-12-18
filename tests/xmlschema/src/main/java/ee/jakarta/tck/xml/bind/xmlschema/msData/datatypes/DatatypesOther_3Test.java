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
public class DatatypesOther_3Test extends MultiSchemaTestSupport {

    public DatatypesOther_3Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=1ko
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language008_2109() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=X-2o
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language009_2110() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * Legacy test case: language009_2110.v
     */
    @Test
    @Tag("positive")
    public void language009_2110_document() throws Exception {
        validDocument("language.xsd", "language009.xml", "language009_2110-language009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language009_2110_validationCheck() throws Exception {
        validationCheck("language.xsd", "language009.xml");
    }

    /**
     * TEST :Facet Schemas for string : xsd:language doesn't quite follow the spec syntax
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language010_2111() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long001_2167() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long002_2168() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * Legacy test case: long002_2168.v
     */
    @Test
    @Tag("positive")
    public void long002_2168_document() throws Exception {
        validDocument("long.xsd", "long002.xml", "long002_2168-long002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long002_2168_validationCheck() throws Exception {
        validationCheck("long.xsd", "long002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long003_2169() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * Legacy test case: long003_2169.v
     */
    @Test
    @Tag("positive")
    public void long003_2169_document() throws Exception {
        validDocument("long.xsd", "long003.xml", "long003_2169-long003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long003_2169_validationCheck() throws Exception {
        validationCheck("long.xsd", "long003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long004_2170() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * Legacy test case: long004_2170.v
     */
    @Test
    @Tag("positive")
    public void long004_2170_document() throws Exception {
        validDocument("long.xsd", "long004.xml", "long004_2170-long004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long004_2170_validationCheck() throws Exception {
        validationCheck("long.xsd", "long004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-9223372036854775808
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long005_2171() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * Legacy test case: long005_2171.v
     */
    @Test
    @Tag("positive")
    public void long005_2171_document() throws Exception {
        validDocument("long.xsd", "long005.xml", "long005_2171-long005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long005_2171_validationCheck() throws Exception {
        validationCheck("long.xsd", "long005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-9223372036854775809
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long006_2172() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=9223372036854775807
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long007_2173() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * Legacy test case: long007_2173.v
     */
    @Test
    @Tag("positive")
    public void long007_2173_document() throws Exception {
        validDocument("long.xsd", "long007.xml", "long007_2173-long007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long007_2173_validationCheck() throws Exception {
        validationCheck("long.xsd", "long007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=9223372036854775808
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long008_2174() throws Exception {
        checkSignature("long.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Test for simpleType list of Long
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long009_2175() throws Exception {
        checkSignature("long009.xsd");
    }

    /**
     * Legacy test case: long009_2175.v
     */
    @Test
    @Tag("positive")
    public void long009_2175_document() throws Exception {
        validDocument("long009.xsd", "long009.xml", "long009_2175-long009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long009_2175_validationCheck() throws Exception {
        validationCheck("long009.xsd", "long009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger001_2162() throws Exception {
        checkSignature("negativeInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger002_2163() throws Exception {
        checkSignature("negativeInteger.xsd");
    }

    /**
     * Legacy test case: negativeInteger002_2163.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger002_2163_document() throws Exception {
        validDocument("negativeInteger.xsd",
                "negativeInteger002.xml", "negativeinteger002_2163-negativeInteger002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger002_2163_validationCheck() throws Exception {
        validationCheck("negativeInteger.xsd", "negativeInteger002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger003_2164() throws Exception {
        checkSignature("negativeInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger004_2165() throws Exception {
        checkSignature("negativeInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-12345678901234567890123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger005_2166() throws Exception {
        checkSignature("negativeInteger.xsd");
    }

    /**
     * Legacy test case: negativeInteger005_2166.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger005_2166_document() throws Exception {
        validDocument("negativeInteger.xsd",
                "negativeInteger005.xml", "negativeinteger005_2166-negativeInteger005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger005_2166_validationCheck() throws Exception {
        validationCheck("negativeInteger.xsd", "negativeInteger005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger001_2202() throws Exception {
        checkSignature("nonNegativeInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger002_2203() throws Exception {
        checkSignature("nonNegativeInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger003_2204() throws Exception {
        checkSignature("nonNegativeInteger.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger003_2204.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger003_2204_document() throws Exception {
        validDocument("nonNegativeInteger.xsd",
                "nonNegativeInteger003.xml", "nonnegativeinteger003_2204-nonNegativeInteger003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger003_2204_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger.xsd", "nonNegativeInteger003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger004_2205() throws Exception {
        checkSignature("nonNegativeInteger.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger004_2205.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger004_2205_document() throws Exception {
        validDocument("nonNegativeInteger.xsd",
                "nonNegativeInteger004.xml", "nonnegativeinteger004_2205-nonNegativeInteger004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger004_2205_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger.xsd", "nonNegativeInteger004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=12345678901234567890123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger005_2206() throws Exception {
        checkSignature("nonNegativeInteger.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger005_2206.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger005_2206_document() throws Exception {
        validDocument("nonNegativeInteger.xsd",
                "nonNegativeInteger005.xml", "nonnegativeinteger005_2206-nonNegativeInteger005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger005_2206_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger.xsd", "nonNegativeInteger005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger001_2157() throws Exception {
        checkSignature("nonPositiveInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger002_2158() throws Exception {
        checkSignature("nonPositiveInteger.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger002_2158.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger002_2158_document() throws Exception {
        validDocument("nonPositiveInteger.xsd",
                "nonPositiveInteger002.xml", "nonpositiveinteger002_2158-nonPositiveInteger002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger002_2158_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger.xsd", "nonPositiveInteger002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger003_2159() throws Exception {
        checkSignature("nonPositiveInteger.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger003_2159.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger003_2159_document() throws Exception {
        validDocument("nonPositiveInteger.xsd",
                "nonPositiveInteger003.xml", "nonpositiveinteger003_2159-nonPositiveInteger003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger003_2159_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger.xsd", "nonPositiveInteger003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger004_2160() throws Exception {
        checkSignature("nonPositiveInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-12345678901234567890123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger005_2161() throws Exception {
        checkSignature("nonPositiveInteger.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger005_2161.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger005_2161_document() throws Exception {
        validDocument("nonPositiveInteger.xsd",
                "nonPositiveInteger005.xml", "nonpositiveinteger005_2161-nonPositiveInteger005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger005_2161_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger.xsd", "nonPositiveInteger005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString001_2095() throws Exception {
        checkSignature("normalizedString.xsd");
    }

    /**
     * Legacy test case: normalizedString001_2095.v
     */
    @Test
    @Tag("positive")
    public void normalizedString001_2095_document() throws Exception {
        validDocument("normalizedString.xsd",
                "normalizedString001.xml", "normalizedstring001_2095-normalizedString001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString001_2095_validationCheck() throws Exception {
        validationCheck("normalizedString.xsd", "normalizedString001.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=test line
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString002_2096() throws Exception {
        checkSignature("normalizedString.xsd");
    }

    /**
     * Legacy test case: normalizedString002_2096.v
     */
    @Test
    @Tag("positive")
    public void normalizedString002_2096_document() throws Exception {
        validDocument("normalizedString.xsd",
                "normalizedString002.xml", "normalizedstring002_2096-normalizedString002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString002_2096_validationCheck() throws Exception {
        validationCheck("normalizedString.xsd", "normalizedString002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=test line
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString003_2097() throws Exception {
        checkSignature("normalizedString.xsd");
    }

    /**
     * Legacy test case: normalizedString003_2097.v
     */
    @Test
    @Tag("positive")
    public void normalizedString003_2097_document() throws Exception {
        validDocument("normalizedString.xsd",
                "normalizedString003.xml", "normalizedstring003_2097-normalizedString003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString003_2097_validationCheck() throws Exception {
        validationCheck("normalizedString.xsd", "normalizedString003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger001_2235() throws Exception {
        checkSignature("positiveInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger002_2236() throws Exception {
        checkSignature("positiveInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger003_2237() throws Exception {
        checkSignature("positiveInteger.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger004_2238() throws Exception {
        checkSignature("positiveInteger.xsd");
    }

    /**
     * Legacy test case: positiveInteger004_2238.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger004_2238_document() throws Exception {
        validDocument("positiveInteger.xsd",
                "positiveInteger004.xml", "positiveinteger004_2238-positiveInteger004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger004_2238_validationCheck() throws Exception {
        validationCheck("positiveInteger.xsd", "positiveInteger004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=12345678901234567890123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger005_2239() throws Exception {
        checkSignature("positiveInteger.xsd");
    }

    /**
     * Legacy test case: positiveInteger005_2239.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger005_2239_document() throws Exception {
        validDocument("positiveInteger.xsd",
                "positiveInteger005.xml", "positiveinteger005_2239-positiveInteger005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger005_2239_validationCheck() throws Exception {
        validationCheck("positiveInteger.xsd", "positiveInteger005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short001_2184() throws Exception {
        checkSignature("short.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short002_2185() throws Exception {
        checkSignature("short.xsd");
    }

    /**
     * Legacy test case: short002_2185.v
     */
    @Test
    @Tag("positive")
    public void short002_2185_document() throws Exception {
        validDocument("short.xsd", "short002.xml", "short002_2185-short002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short002_2185_validationCheck() throws Exception {
        validationCheck("short.xsd", "short002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short003_2186() throws Exception {
        checkSignature("short.xsd");
    }

    /**
     * Legacy test case: short003_2186.v
     */
    @Test
    @Tag("positive")
    public void short003_2186_document() throws Exception {
        validDocument("short.xsd", "short003.xml", "short003_2186-short003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short003_2186_validationCheck() throws Exception {
        validationCheck("short.xsd", "short003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short004_2187() throws Exception {
        checkSignature("short.xsd");
    }

    /**
     * Legacy test case: short004_2187.v
     */
    @Test
    @Tag("positive")
    public void short004_2187_document() throws Exception {
        validDocument("short.xsd", "short004.xml", "short004_2187-short004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short004_2187_validationCheck() throws Exception {
        validationCheck("short.xsd", "short004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=32767
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short005_2188() throws Exception {
        checkSignature("short.xsd");
    }

    /**
     * Legacy test case: short005_2188.v
     */
    @Test
    @Tag("positive")
    public void short005_2188_document() throws Exception {
        validDocument("short.xsd", "short005.xml", "short005_2188-short005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short005_2188_validationCheck() throws Exception {
        validationCheck("short.xsd", "short005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=32768
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short006_2189() throws Exception {
        checkSignature("short.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-32768
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short007_2190() throws Exception {
        checkSignature("short.xsd");
    }

    /**
     * Legacy test case: short007_2190.v
     */
    @Test
    @Tag("positive")
    public void short007_2190_document() throws Exception {
        validDocument("short.xsd", "short007.xml", "short007_2190-short007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short007_2190_validationCheck() throws Exception {
        validationCheck("short.xsd", "short007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-32769
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short008_2191() throws Exception {
        checkSignature("short.xsd");
    }
}
