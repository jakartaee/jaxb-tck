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
public class NameTest extends MultiSchemaTestSupport {

    public NameTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name001_2112() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=_foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name002_2113() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name002_2113.v
     */
    @Test
    @Tag("positive")
    public void Name002_2113_document() throws Exception {
        validDocument("Name.xsd", "Name002.xml", "name002_2113-Name002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name002_2113_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo124
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name003_2114() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name003_2114.v
     */
    @Test
    @Tag("positive")
    public void Name003_2114_document() throws Exception {
        validDocument("Name.xsd", "Name003.xml", "name003_2114-Name003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name003_2114_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1fo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name004_2115() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=.foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name005_2116() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name006_2117() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=fo_124-.sda3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name007_2118() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name007_2118.v
     */
    @Test
    @Tag("positive")
    public void Name007_2118_document() throws Exception {
        validDocument("Name.xsd", "Name007.xml", "name007_2118-Name007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name007_2118_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name008_2119() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name008_2119.v
     */
    @Test
    @Tag("positive")
    public void Name008_2119_document() throws Exception {
        validDocument("Name.xsd", "Name008.xml", "name008_2119-Name008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name008_2119_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=:foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name009_2120() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name009_2120.v
     */
    @Test
    @Tag("positive")
    public void Name009_2120_document() throws Exception {
        validDocument("Name.xsd", "Name009.xml", "name009_2120-Name009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name009_2120_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:_foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name010_2121() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name010_2121.v
     */
    @Test
    @Tag("positive")
    public void Name010_2121_document() throws Exception {
        validDocument("Name.xsd", "Name010.xml", "name010_2121-Name010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name010_2121_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name010.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:fo124
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name011_2122() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name011_2122.v
     */
    @Test
    @Tag("positive")
    public void Name011_2122_document() throws Exception {
        validDocument("Name.xsd", "Name011.xml", "name011_2122-Name011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name011_2122_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name011.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:1fo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name012_2123() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name012_2123.v
     */
    @Test
    @Tag("positive")
    public void Name012_2123_document() throws Exception {
        validDocument("Name.xsd", "Name012.xml", "name012_2123-Name012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name012_2123_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name012.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:.foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name013_2124() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name013_2124.v
     */
    @Test
    @Tag("positive")
    public void Name013_2124_document() throws Exception {
        validDocument("Name.xsd", "Name013.xml", "name013_2124-Name013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name013_2124_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name013.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:'-foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name014_2125() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:fo_124-.sda3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name015_2126() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name015_2126.v
     */
    @Test
    @Tag("positive")
    public void Name015_2126_document() throws Exception {
        validDocument("Name.xsd", "Name015.xml", "name015_2126-Name015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name015_2126_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name015.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:fo_124-.s:da3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name016_2127() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * Legacy test case: Name016_2127.v
     */
    @Test
    @Tag("positive")
    public void Name016_2127_document() throws Exception {
        validDocument("Name.xsd", "Name016.xml", "name016_2127-Name016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name016_2127_validationCheck() throws Exception {
        validationCheck("Name.xsd", "Name016.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=&#64;test
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name017_2128() throws Exception {
        checkSignature("Name.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=//foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name018_2129() throws Exception {
        checkSignature("Name.xsd");
    }
}
