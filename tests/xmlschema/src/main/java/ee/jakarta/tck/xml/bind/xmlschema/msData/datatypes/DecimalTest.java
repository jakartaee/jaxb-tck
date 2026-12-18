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
public class DecimalTest extends MultiSchemaTestSupport {

    public DecimalTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal001_1875() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal002_1876() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal002_1876.v
     */
    @Test
    @Tag("positive")
    public void decimal002_1876_document() throws Exception {
        validDocument("decimal.xsd", "decimal002.xml", "decimal002_1876-decimal002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal002_1876_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal003_1877() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal003_1877.v
     */
    @Test
    @Tag("positive")
    public void decimal003_1877_document() throws Exception {
        validDocument("decimal.xsd", "decimal003.xml", "decimal003_1877-decimal003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal003_1877_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal004_1878() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal004_1878.v
     */
    @Test
    @Tag("positive")
    public void decimal004_1878_document() throws Exception {
        validDocument("decimal.xsd", "decimal004.xml", "decimal004_1878-decimal004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal004_1878_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal005_1879() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal005_1879.v
     */
    @Test
    @Tag("positive")
    public void decimal005_1879_document() throws Exception {
        validDocument("decimal.xsd", "decimal005.xml", "decimal005_1879-decimal005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal005_1879_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+0.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal006_1880() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal006_1880.v
     */
    @Test
    @Tag("positive")
    public void decimal006_1880_document() throws Exception {
        validDocument("decimal.xsd", "decimal006.xml", "decimal006_1880-decimal006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal006_1880_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-0.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal007_1881() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal007_1881.v
     */
    @Test
    @Tag("positive")
    public void decimal007_1881_document() throws Exception {
        validDocument("decimal.xsd", "decimal007.xml", "decimal007_1881-decimal007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal007_1881_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal008_1882() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal008_1882.v
     */
    @Test
    @Tag("positive")
    public void decimal008_1882_document() throws Exception {
        validDocument("decimal.xsd", "decimal008.xml", "decimal008_1882-decimal008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal008_1882_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal009_1883() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal009_1883.v
     */
    @Test
    @Tag("positive")
    public void decimal009_1883_document() throws Exception {
        validDocument("decimal.xsd", "decimal009.xml", "decimal009_1883-decimal009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal009_1883_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal010_1884() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal010_1884.v
     */
    @Test
    @Tag("positive")
    public void decimal010_1884_document() throws Exception {
        validDocument("decimal.xsd", "decimal010.xml", "decimal010_1884-decimal010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal010_1884_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal010.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal011_1885() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal011_1885.v
     */
    @Test
    @Tag("positive")
    public void decimal011_1885_document() throws Exception {
        validDocument("decimal.xsd", "decimal011.xml", "decimal011_1885-decimal011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal011_1885_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal011.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=12678967.543233
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal012_1886() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal012_1886.v
     */
    @Test
    @Tag("positive")
    public void decimal012_1886_document() throws Exception {
        validDocument("decimal.xsd", "decimal012.xml", "decimal012_1886-decimal012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal012_1886_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal012.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=100000.00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal013_1887() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal013_1887.v
     */
    @Test
    @Tag("positive")
    public void decimal013_1887_document() throws Exception {
        validDocument("decimal.xsd", "decimal013.xml", "decimal013_1887-decimal013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal013_1887_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal013.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=987654321098765432
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal014_1888() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal014_1888.v
     */
    @Test
    @Tag("positive")
    public void decimal014_1888_document() throws Exception {
        validDocument("decimal.xsd", "decimal014.xml", "decimal014_1888-decimal014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal014_1888_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal014.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=9876543210987654321098765432
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal015_1889() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal015_1889.v
     */
    @Test
    @Tag("positive")
    public void decimal015_1889_document() throws Exception {
        validDocument("decimal.xsd", "decimal015.xml", "decimal015_1889-decimal015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal015_1889_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal015.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=12345678901234567890123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal016_1890() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * Legacy test case: decimal016_1890.v
     */
    @Test
    @Tag("positive")
    public void decimal016_1890_document() throws Exception {
        validDocument("decimal.xsd", "decimal016.xml", "decimal016_1890-decimal016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal016_1890_validationCheck() throws Exception {
        validationCheck("decimal.xsd", "decimal016.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=e
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal017_1891() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=E
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal018_1892() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1E4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal019_1893() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal020_1894() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal021_1895() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal022_1896() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=13.1513.561
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal023_1897() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=ABCDEF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal024_1898() throws Exception {
        checkSignature("decimal.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=123.456E4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal025_1899() throws Exception {
        checkSignature("decimal.xsd");
    }
}
