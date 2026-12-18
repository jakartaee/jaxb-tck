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
public class BooleanTest extends MultiSchemaTestSupport {

    public BooleanTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean001_1857() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=true
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean002_1858() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * Legacy test case: boolean002_1858.v
     */
    @Test
    @Tag("positive")
    public void boolean002_1858_document() throws Exception {
        validDocument("boolean.xsd", "boolean002.xml", "boolean002_1858-boolean002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void boolean002_1858_validationCheck() throws Exception {
        validationCheck("boolean.xsd", "boolean002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean003_1859() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * Legacy test case: boolean003_1859.v
     */
    @Test
    @Tag("positive")
    public void boolean003_1859_document() throws Exception {
        validDocument("boolean.xsd", "boolean003.xml", "boolean003_1859-boolean003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void boolean003_1859_validationCheck() throws Exception {
        validationCheck("boolean.xsd", "boolean003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=false
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean004_1860() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * Legacy test case: boolean004_1860.v
     */
    @Test
    @Tag("positive")
    public void boolean004_1860_document() throws Exception {
        validDocument("boolean.xsd", "boolean004.xml", "boolean004_1860-boolean004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void boolean004_1860_validationCheck() throws Exception {
        validationCheck("boolean.xsd", "boolean004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean005_1861() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * Legacy test case: boolean005_1861.v
     */
    @Test
    @Tag("positive")
    public void boolean005_1861_document() throws Exception {
        validDocument("boolean.xsd", "boolean005.xml", "boolean005_1861-boolean005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void boolean005_1861_validationCheck() throws Exception {
        validationCheck("boolean.xsd", "boolean005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean006_1862() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean007_1863() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean008_1864() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=+0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean009_1865() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=False
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean010_1866() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=True
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean011_1867() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=TRUE
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean012_1868() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=FALSE
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean013_1869() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=t
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean014_1870() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=f
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean015_1871() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=T
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean016_1872() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=F
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean017_1873() throws Exception {
        checkSignature("boolean.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Test simpleType list with boolean
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void boolean018_1874() throws Exception {
        checkSignature("boolean018.xsd");
    }

    /**
     * Legacy test case: boolean018_1874.v
     */
    @Test
    @Tag("positive")
    public void boolean018_1874_document() throws Exception {
        validDocument("boolean018.xsd", "boolean018.xml", "boolean018_1874-boolean018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void boolean018_1874_validationCheck() throws Exception {
        validationCheck("boolean018.xsd", "boolean018.xml");
    }
}
