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
public class FloatTest extends MultiSchemaTestSupport {

    public FloatTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float001_1900() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float002_1901() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float002_1901.v
     */
    @Test
    @Tag("positive")
    public void float002_1901_document() throws Exception {
        validDocument("float.xsd", "float002.xml", "float002_1901-float002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float002_1901_validationCheck() throws Exception {
        validationCheck("float.xsd", "float002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1E2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float003_1902() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float003_1902.v
     */
    @Test
    @Tag("positive")
    public void float003_1902_document() throws Exception {
        validDocument("float.xsd", "float003.xml", "float003_1902-float003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float003_1902_validationCheck() throws Exception {
        validationCheck("float.xsd", "float003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1e2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float004_1903() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float004_1903.v
     */
    @Test
    @Tag("positive")
    public void float004_1903_document() throws Exception {
        validDocument("float.xsd", "float004.xml", "float004_1903-float004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float004_1903_validationCheck() throws Exception {
        validationCheck("float.xsd", "float004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float005_1904() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float005_1904.v
     */
    @Test
    @Tag("positive")
    public void float005_1904_document() throws Exception {
        validDocument("float.xsd", "float005.xml", "float005_1904-float005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float005_1904_validationCheck() throws Exception {
        validationCheck("float.xsd", "float005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float006_1905() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float006_1905.v
     */
    @Test
    @Tag("positive")
    public void float006_1905_document() throws Exception {
        validDocument("float.xsd", "float006.xml", "float006_1905-float006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float006_1905_validationCheck() throws Exception {
        validationCheck("float.xsd", "float006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float007_1906() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float007_1906.v
     */
    @Test
    @Tag("positive")
    public void float007_1906_document() throws Exception {
        validDocument("float.xsd", "float007.xml", "float007_1906-float007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float007_1906_validationCheck() throws Exception {
        validationCheck("float.xsd", "float007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float008_1907() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float008_1907.v
     */
    @Test
    @Tag("positive")
    public void float008_1907_document() throws Exception {
        validDocument("float.xsd", "float008.xml", "float008_1907-float008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float008_1907_validationCheck() throws Exception {
        validationCheck("float.xsd", "float008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+0.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float009_1908() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float009_1908.v
     */
    @Test
    @Tag("positive")
    public void float009_1908_document() throws Exception {
        validDocument("float.xsd", "float009.xml", "float009_1908-float009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float009_1908_validationCheck() throws Exception {
        validationCheck("float.xsd", "float009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-0.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float010_1909() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float010_1909.v
     */
    @Test
    @Tag("positive")
    public void float010_1909_document() throws Exception {
        validDocument("float.xsd", "float010.xml", "float010_1909-float010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float010_1909_validationCheck() throws Exception {
        validationCheck("float.xsd", "float010.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float011_1910() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float011_1910.v
     */
    @Test
    @Tag("positive")
    public void float011_1910_document() throws Exception {
        validDocument("float.xsd", "float011.xml", "float011_1910-float011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float011_1910_validationCheck() throws Exception {
        validationCheck("float.xsd", "float011.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float012_1911() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float012_1911.v
     */
    @Test
    @Tag("positive")
    public void float012_1911_document() throws Exception {
        validDocument("float.xsd", "float012.xml", "float012_1911-float012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float012_1911_validationCheck() throws Exception {
        validationCheck("float.xsd", "float012.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float013_1912() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float013_1912.v
     */
    @Test
    @Tag("positive")
    public void float013_1912_document() throws Exception {
        validDocument("float.xsd", "float013.xml", "float013_1912-float013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float013_1912_validationCheck() throws Exception {
        validationCheck("float.xsd", "float013.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float014_1913() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float014_1913.v
     */
    @Test
    @Tag("positive")
    public void float014_1913_document() throws Exception {
        validDocument("float.xsd", "float014.xml", "float014_1913-float014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float014_1913_validationCheck() throws Exception {
        validationCheck("float.xsd", "float014.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=e
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float015_1914() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=E
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float016_1915() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1E4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float017_1916() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float017_1916.v
     */
    @Test
    @Tag("positive")
    public void float017_1916_document() throws Exception {
        validDocument("float.xsd", "float017.xml", "float017_1916-float017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float017_1916_validationCheck() throws Exception {
        validationCheck("float.xsd", "float017.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float018_1917() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float019_1918() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float019_1918.v
     */
    @Test
    @Tag("positive")
    public void float019_1918_document() throws Exception {
        validDocument("float.xsd", "float019.xml", "float019_1918-float019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float019_1918_validationCheck() throws Exception {
        validationCheck("float.xsd", "float019.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float020_1919() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float020_1919.v
     */
    @Test
    @Tag("positive")
    public void float020_1919_document() throws Exception {
        validDocument("float.xsd", "float020.xml", "float020_1919-float020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float020_1919_validationCheck() throws Exception {
        validationCheck("float.xsd", "float020.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float021_1920() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float021_1920.v
     */
    @Test
    @Tag("positive")
    public void float021_1920_document() throws Exception {
        validDocument("float.xsd", "float021.xml", "float021_1920-float021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float021_1920_validationCheck() throws Exception {
        validationCheck("float.xsd", "float021.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float022_1921() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float023_1922() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=inf
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float024_1923() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=nan
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float025_1924() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=NAN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float026_1925() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1267.432x10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float027_1926() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1267.43233E12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float028_1927() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float028_1927.v
     */
    @Test
    @Tag("positive")
    public void float028_1927_document() throws Exception {
        validDocument("float.xsd", "float028.xml", "float028_1927-float028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float028_1927_validationCheck() throws Exception {
        validationCheck("float.xsd", "float028.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=12.78E-2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float029_1928() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float029_1928.v
     */
    @Test
    @Tag("positive")
    public void float029_1928_document() throws Exception {
        validDocument("float.xsd", "float029.xml", "float029_1928-float029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float029_1928_validationCheck() throws Exception {
        validationCheck("float.xsd", "float029.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=2.3e-38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float030_1929() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float030_1929.v
     */
    @Test
    @Tag("positive")
    public void float030_1929_document() throws Exception {
        validDocument("float.xsd", "float030.xml", "float030_1929-float030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float030_1929_validationCheck() throws Exception {
        validationCheck("float.xsd", "float030.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=3.4e38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float031_1930() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float031_1930.v
     */
    @Test
    @Tag("positive")
    public void float031_1930_document() throws Exception {
        validDocument("float.xsd", "float031.xml", "float031_1930-float031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float031_1930_validationCheck() throws Exception {
        validationCheck("float.xsd", "float031.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=00.121
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float032_1931() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float032_1931.v
     */
    @Test
    @Tag("positive")
    public void float032_1931_document() throws Exception {
        validDocument("float.xsd", "float032.xml", "float032_1931-float032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float032_1931_validationCheck() throws Exception {
        validationCheck("float.xsd", "float032.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=021.22
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float033_1932() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float033_1932.v
     */
    @Test
    @Tag("positive")
    public void float033_1932_document() throws Exception {
        validDocument("float.xsd", "float033.xml", "float033_1932-float033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float033_1932_validationCheck() throws Exception {
        validationCheck("float.xsd", "float033.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=00.00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float034_1933() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * Legacy test case: float034_1933.v
     */
    @Test
    @Tag("positive")
    public void float034_1933_document() throws Exception {
        validDocument("float.xsd", "float034.xml", "float034_1933-float034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float034_1933_validationCheck() throws Exception {
        validationCheck("float.xsd", "float034.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1E4.4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float035_1934() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=13.1513.561
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float036_1935() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=ABCDEF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float037_1936() throws Exception {
        checkSignature("float.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Test for simpleType of float
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float038_1937() throws Exception {
        checkSignature("float038.xsd");
    }

    /**
     * Legacy test case: float038_1937.v
     */
    @Test
    @Tag("positive")
    public void float038_1937_document() throws Exception {
        validDocument("float038.xsd", "float038.xml", "float038_1937-float038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float038_1937_validationCheck() throws Exception {
        validationCheck("float038.xsd", "float038.xml");
    }

    /**
     * TEST :Facet Schemas for string : all valid float values
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float039_1938() throws Exception {
        checkSignature("float039.xsd");
    }

    /**
     * Legacy test case: float039_1938.v
     */
    @Test
    @Tag("positive")
    public void float039_1938_document() throws Exception {
        validDocument("float039.xsd", "float039.xml", "float039_1938-float039.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float039_1938_validationCheck() throws Exception {
        validationCheck("float039.xsd", "float039.xml");
    }
}
