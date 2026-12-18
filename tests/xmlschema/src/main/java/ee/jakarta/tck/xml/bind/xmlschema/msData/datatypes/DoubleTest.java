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
public class DoubleTest extends MultiSchemaTestSupport {

    public DoubleTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double001_1939() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double002_1940() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double002_1940.v
     */
    @Test
    @Tag("positive")
    public void double002_1940_document() throws Exception {
        validDocument("double.xsd", "double002.xml", "double002_1940-double002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double002_1940_validationCheck() throws Exception {
        validationCheck("double.xsd", "double002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1E2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double003_1941() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double003_1941.v
     */
    @Test
    @Tag("positive")
    public void double003_1941_document() throws Exception {
        validDocument("double.xsd", "double003.xml", "double003_1941-double003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double003_1941_validationCheck() throws Exception {
        validationCheck("double.xsd", "double003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1e2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double004_1942() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double004_1942.v
     */
    @Test
    @Tag("positive")
    public void double004_1942_document() throws Exception {
        validDocument("double.xsd", "double004.xml", "double004_1942-double004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double004_1942_validationCheck() throws Exception {
        validationCheck("double.xsd", "double004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double005_1943() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double005_1943.v
     */
    @Test
    @Tag("positive")
    public void double005_1943_document() throws Exception {
        validDocument("double.xsd", "double005.xml", "double005_1943-double005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double005_1943_validationCheck() throws Exception {
        validationCheck("double.xsd", "double005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double006_1944() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double006_1944.v
     */
    @Test
    @Tag("positive")
    public void double006_1944_document() throws Exception {
        validDocument("double.xsd", "double006.xml", "double006_1944-double006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double006_1944_validationCheck() throws Exception {
        validationCheck("double.xsd", "double006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double007_1945() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double007_1945.v
     */
    @Test
    @Tag("positive")
    public void double007_1945_document() throws Exception {
        validDocument("double.xsd", "double007.xml", "double007_1945-double007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double007_1945_validationCheck() throws Exception {
        validationCheck("double.xsd", "double007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double008_1946() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double008_1946.v
     */
    @Test
    @Tag("positive")
    public void double008_1946_document() throws Exception {
        validDocument("double.xsd", "double008.xml", "double008_1946-double008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double008_1946_validationCheck() throws Exception {
        validationCheck("double.xsd", "double008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+0.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double009_1947() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double009_1947.v
     */
    @Test
    @Tag("positive")
    public void double009_1947_document() throws Exception {
        validDocument("double.xsd", "double009.xml", "double009_1947-double009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double009_1947_validationCheck() throws Exception {
        validationCheck("double.xsd", "double009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-0.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double010_1948() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double010_1948.v
     */
    @Test
    @Tag("positive")
    public void double010_1948_document() throws Exception {
        validDocument("double.xsd", "double010.xml", "double010_1948-double010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double010_1948_validationCheck() throws Exception {
        validationCheck("double.xsd", "double010.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double011_1949() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double011_1949.v
     */
    @Test
    @Tag("positive")
    public void double011_1949_document() throws Exception {
        validDocument("double.xsd", "double011.xml", "double011_1949-double011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double011_1949_validationCheck() throws Exception {
        validationCheck("double.xsd", "double011.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double012_1950() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double012_1950.v
     */
    @Test
    @Tag("positive")
    public void double012_1950_document() throws Exception {
        validDocument("double.xsd", "double012.xml", "double012_1950-double012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double012_1950_validationCheck() throws Exception {
        validationCheck("double.xsd", "double012.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double013_1951() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double013_1951.v
     */
    @Test
    @Tag("positive")
    public void double013_1951_document() throws Exception {
        validDocument("double.xsd", "double013.xml", "double013_1951-double013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double013_1951_validationCheck() throws Exception {
        validationCheck("double.xsd", "double013.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double014_1952() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double014_1952.v
     */
    @Test
    @Tag("positive")
    public void double014_1952_document() throws Exception {
        validDocument("double.xsd", "double014.xml", "double014_1952-double014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double014_1952_validationCheck() throws Exception {
        validationCheck("double.xsd", "double014.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=e
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double015_1953() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=E
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double016_1954() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1E4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double017_1955() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double017_1955.v
     */
    @Test
    @Tag("positive")
    public void double017_1955_document() throws Exception {
        validDocument("double.xsd", "double017.xml", "double017_1955-double017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double017_1955_validationCheck() throws Exception {
        validationCheck("double.xsd", "double017.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double018_1956() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double019_1957() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double019_1957.v
     */
    @Test
    @Tag("positive")
    public void double019_1957_document() throws Exception {
        validDocument("double.xsd", "double019.xml", "double019_1957-double019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double019_1957_validationCheck() throws Exception {
        validationCheck("double.xsd", "double019.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double020_1958() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double020_1958.v
     */
    @Test
    @Tag("positive")
    public void double020_1958_document() throws Exception {
        validDocument("double.xsd", "double020.xml", "double020_1958-double020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double020_1958_validationCheck() throws Exception {
        validationCheck("double.xsd", "double020.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double021_1959() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double021_1959.v
     */
    @Test
    @Tag("positive")
    public void double021_1959_document() throws Exception {
        validDocument("double.xsd", "double021.xml", "double021_1959-double021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double021_1959_validationCheck() throws Exception {
        validationCheck("double.xsd", "double021.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double022_1960() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double023_1961() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=inf
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double024_1962() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=nan
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double025_1963() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=NAN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double026_1964() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=8.98e307
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double027_1965() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double027_1965.v
     */
    @Test
    @Tag("positive")
    public void double027_1965_document() throws Exception {
        validDocument("double.xsd", "double027.xml", "double027_1965-double027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double027_1965_validationCheck() throws Exception {
        validationCheck("double.xsd", "double027.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=2.22e-308
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double028_1966() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * Legacy test case: double028_1966.v
     */
    @Test
    @Tag("positive")
    public void double028_1966_document() throws Exception {
        validDocument("double.xsd", "double028.xml", "double028_1966-double028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double028_1966_validationCheck() throws Exception {
        validationCheck("double.xsd", "double028.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=ABCDEF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double029_1967() throws Exception {
        checkSignature("double.xsd");
    }

    /**
     * TEST :Facet Schemas for string : all valid double values
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double030_1968() throws Exception {
        checkSignature("double030.xsd");
    }

    /**
     * Legacy test case: double030_1968.v
     */
    @Test
    @Tag("positive")
    public void double030_1968_document() throws Exception {
        validDocument("double030.xsd", "double030.xml", "double030_1968-double030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double030_1968_validationCheck() throws Exception {
        validationCheck("double030.xsd", "double030.xml");
    }
}
