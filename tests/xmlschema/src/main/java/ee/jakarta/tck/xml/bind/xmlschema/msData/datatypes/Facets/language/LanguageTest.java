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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.language;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/language/jaxb}.
 */
public class LanguageTest extends MultiSchemaTestSupport {

    public LanguageTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.language");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=en and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_enumeration001_1428() throws Exception {
        checkSignature("language_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=en and document value=en
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_enumeration002_1429() throws Exception {
        checkSignature("language_enumeration002.xsd");
    }

    /**
     * Legacy test case: language_enumeration002_1429.v
     */
    @Test
    @Tag("positive")
    public void language_enumeration002_1429_document() throws Exception {
        validDocument("language_enumeration002.xsd",
                "language_enumeration002.xml", "language_enumeration002_1429-language_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_enumeration002_1429_validationCheck() throws Exception {
        validationCheck("language_enumeration002.xsd", "language_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=en fr de and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_enumeration003_1430() throws Exception {
        checkSignature("language_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=en fr de and document value=en
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_enumeration004_1431() throws Exception {
        checkSignature("language_enumeration004.xsd");
    }

    /**
     * Legacy test case: language_enumeration004_1431.v
     */
    @Test
    @Tag("positive")
    public void language_enumeration004_1431_document() throws Exception {
        validDocument("language_enumeration004.xsd",
                "language_enumeration004.xml", "language_enumeration004_1431-language_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_enumeration004_1431_validationCheck() throws Exception {
        validationCheck("language_enumeration004.xsd", "language_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_length001_1417() throws Exception {
        checkSignature("language_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_length002_1418() throws Exception {
        checkSignature("language_length002.xsd");
    }

    /**
     * Legacy test case: language_length002_1418.v
     */
    @Test
    @Tag("positive")
    public void language_length002_1418_document() throws Exception {
        validDocument("language_length002.xsd",
                "language_length002.xml", "language_length002_1418-language_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_length002_1418_validationCheck() throws Exception {
        validationCheck("language_length002.xsd", "language_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_length003_1419() throws Exception {
        checkSignature("language_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_maxLength001_1424() throws Exception {
        checkSignature("language_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_maxLength002_1425() throws Exception {
        checkSignature("language_maxLength002.xsd");
    }

    /**
     * Legacy test case: language_maxLength002_1425.v
     */
    @Test
    @Tag("positive")
    public void language_maxLength002_1425_document() throws Exception {
        validDocument("language_maxLength002.xsd",
                "language_maxLength002.xml", "language_maxlength002_1425-language_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_maxLength002_1425_validationCheck() throws Exception {
        validationCheck("language_maxLength002.xsd", "language_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_maxLength003_1426() throws Exception {
        checkSignature("language_maxLength003.xsd");
    }

    /**
     * Legacy test case: language_maxLength003_1426.v
     */
    @Test
    @Tag("positive")
    public void language_maxLength003_1426_document() throws Exception {
        validDocument("language_maxLength003.xsd",
                "language_maxLength003.xml", "language_maxlength003_1426-language_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_maxLength003_1426_validationCheck() throws Exception {
        validationCheck("language_maxLength003.xsd", "language_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_minLength001_1420() throws Exception {
        checkSignature("language_minLength001.xsd");
    }

    /**
     * Legacy test case: language_minLength001_1420.v
     */
    @Test
    @Tag("positive")
    public void language_minLength001_1420_document() throws Exception {
        validDocument("language_minLength001.xsd",
                "language_minLength001.xml", "language_minlength001_1420-language_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_minLength001_1420_validationCheck() throws Exception {
        validationCheck("language_minLength001.xsd", "language_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_minLength002_1421() throws Exception {
        checkSignature("language_minLength002.xsd");
    }

    /**
     * Legacy test case: language_minLength002_1421.v
     */
    @Test
    @Tag("positive")
    public void language_minLength002_1421_document() throws Exception {
        validDocument("language_minLength002.xsd",
                "language_minLength002.xml", "language_minlength002_1421-language_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_minLength002_1421_validationCheck() throws Exception {
        validationCheck("language_minLength002.xsd", "language_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_minLength003_1422() throws Exception {
        checkSignature("language_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_minLength004_1423() throws Exception {
        checkSignature("language_minLength004.xsd");
    }

    /**
     * Legacy test case: language_minLength004_1423.v
     */
    @Test
    @Tag("positive")
    public void language_minLength004_1423_document() throws Exception {
        validDocument("language_minLength004.xsd",
                "language_minLength004.xml", "language_minlength004_1423-language_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_minLength004_1423_validationCheck() throws Exception {
        validationCheck("language_minLength004.xsd", "language_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=en-[a-z]{2} and document value=en-xx
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_pattern001_1427() throws Exception {
        checkSignature("language_pattern001.xsd");
    }

    /**
     * Legacy test case: language_pattern001_1427.v
     */
    @Test
    @Tag("positive")
    public void language_pattern001_1427_document() throws Exception {
        validDocument("language_pattern001.xsd",
                "language_pattern001.xml", "language_pattern001_1427-language_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language_pattern001_1427_validationCheck() throws Exception {
        validationCheck("language_pattern001.xsd", "language_pattern001.xml");
    }
}
