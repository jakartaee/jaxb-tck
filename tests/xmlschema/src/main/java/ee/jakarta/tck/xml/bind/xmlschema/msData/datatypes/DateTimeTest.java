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
public class DateTimeTest extends MultiSchemaTestSupport {

    public DateTimeTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime001_1999() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31T13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime002_2000() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * Legacy test case: dateTime002_2000.v
     */
    @Test
    @Tag("positive")
    public void dateTime002_2000_document() throws Exception {
        validDocument("dateTime.xsd", "dateTime002.xml", "datetime002_2000-dateTime002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime002_2000_validationCheck() throws Exception {
        validationCheck("dateTime.xsd", "dateTime002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime003_2001() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * Legacy test case: dateTime003_2001.v
     */
    @Test
    @Tag("positive")
    public void dateTime003_2001_document() throws Exception {
        validDocument("dateTime.xsd", "dateTime003.xml", "datetime003_2001-dateTime003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime003_2001_validationCheck() throws Exception {
        validationCheck("dateTime.xsd", "dateTime003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1985-102T23:50:30
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime004_2002() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31T13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime005_2003() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * Legacy test case: dateTime005_2003.v
     */
    @Test
    @Tag("positive")
    public void dateTime005_2003_document() throws Exception {
        validDocument("dateTime.xsd", "dateTime005.xml", "datetime005_2003-dateTime005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime005_2003_validationCheck() throws Exception {
        validationCheck("dateTime.xsd", "dateTime005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31T13:20:00+05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime006_2004() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * Legacy test case: dateTime006_2004.v
     */
    @Test
    @Tag("positive")
    public void dateTime006_2004_document() throws Exception {
        validDocument("dateTime.xsd", "dateTime006.xml", "datetime006_2004-dateTime006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime006_2004_validationCheck() throws Exception {
        validationCheck("dateTime.xsd", "dateTime006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31T13:20:00+5:45
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime007_2005() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * Legacy test case: dateTime007_2005.v
     */
    @Test
    @Tag("positive")
    public void dateTime007_2005_document() throws Exception {
        validDocument("dateTime.xsd", "dateTime007.xml", "datetime007_2005-dateTime007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime007_2005_validationCheck() throws Exception {
        validationCheck("dateTime.xsd", "dateTime007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31T13:20:00-5:45
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime008_2006() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * Legacy test case: dateTime008_2006.v
     */
    @Test
    @Tag("positive")
    public void dateTime008_2006_document() throws Exception {
        validDocument("dateTime.xsd", "dateTime008.xml", "datetime008_2006-dateTime008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime008_2006_validationCheck() throws Exception {
        validationCheck("dateTime.xsd", "dateTime008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31T13:20:00Z
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime010_2007() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * Legacy test case: dateTime010_2007.v
     */
    @Test
    @Tag("positive")
    public void dateTime010_2007_document() throws Exception {
        validDocument("dateTime.xsd", "dateTime010.xml", "datetime010_2007-dateTime010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime010_2007_validationCheck() throws Exception {
        validationCheck("dateTime.xsd", "dateTime010.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0000-01-01T00:00:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime011_2008() throws Exception {
        checkSignature("dateTime.xsd");
    }

    /**
     * TEST :Facet Schemas for string : should we allow '+'(plus sign) preceding datetime/date?
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime013_2009() throws Exception {
        checkSignature("datatypes.xsd");
    }
}
