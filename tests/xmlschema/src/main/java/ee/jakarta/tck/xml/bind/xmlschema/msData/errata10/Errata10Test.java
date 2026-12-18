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

package ee.jakarta.tck.xml.bind.xmlschema.msData.errata10;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/errata10/jaxb}.
 *
 * @see <a href="http://www.w3.org/2004/03/xmlschema-errata">http://www.w3.org/2004/03/xmlschema-errata</a>
 */
public class Errata10Test extends MultiSchemaTestSupport {

    public Errata10Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.errata10");
    }

    /**
     * TEST :Primer Errata : E0-23 Clarification: test that facet fractionDigits can be added to all numeric datatypes as
     * long as value is 0 (except for decimal which takes any value)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errA001() throws Exception {
        checkSignature("errA001.xsd");
    }

    /**
     * Legacy test case: errA001.v
     */
    @Test
    @Tag("positive")
    public void errA001_document() throws Exception {
        validDocument("errA001.xsd", "errA001.xml", "erra001-errA001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errA001_validationCheck() throws Exception {
        validationCheck("errA001.xsd", "errA001.xml");
    }

    /**
     * TEST :Primer Errata : E0-10 Error, E1-11 Error: test that ##other namespace is any namespace other than the target
     * namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errA002() throws Exception {
        checkSignature("errA002.xsd", "errA002a.xsd", "errA002b.xsd");
    }

    /**
     * TEST :Primer Errata : E0-15 Error, E2-12 Error: test lexical representation of gMonth
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errA003() throws Exception {
        checkSignature("errA003.xsd");
    }

    /**
     * Legacy test case: errA003.v
     */
    @Test
    @Tag("positive")
    public void errA003_document() throws Exception {
        validDocument("errA003.xsd", "errA003.xml", "erra003-errA003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errA003_validationCheck() throws Exception {
        validationCheck("errA003.xsd", "errA003.xml");
    }

    /**
     * TEST :Primer Errata : E1-40 Clarification: test that anySimpleType whitespace normalization is set to preserve
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errC001() throws Exception {
        checkSignature("errC001.xsd");
    }

    /**
     * Legacy test case: errC001.v
     */
    @Test
    @Tag("positive")
    public void errC001_document() throws Exception {
        validDocument("errC001.xsd", "errC001.xml", "errc001-errC001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errC001_validationCheck() throws Exception {
        validationCheck("errC001.xsd", "errC001.xml");
    }

    /**
     * TEST :Primer Errata : E1-9 Error: version definition of 'schema' is now a normalizedString instead of token
     */
    @Test
    @Tag("positive")
    public void errC002() {
        assertCompiles("errC002.xsd");
    }

    /**
     * TEST :Primer Errata : E1-3 Error: change representation of Model Group Definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errC003() throws Exception {
        checkSignature("errC003.xsd");
    }

    /**
     * TEST :Primer Errata : E1-16 Error: public attribute is now optional and has a value space of token
     */
    @Test
    @Tag("positive")
    public void errC004() {
        assertCompiles("errC004.xsd");
    }

    /**
     * TEST :Primer Errata : E1-13 Error: local element must not have abstract attribute with value true
     */
    @Test
    @Tag("negative")
    public void errC005() {
        assertCompilationFails("errC005.xsd");
    }

    /**
     * TEST :Primer Errata : E1-13 Error: local element must not have abstract attribute with value true
     */
    @Test
    @Tag("negative")
    public void errC006() {
        assertCompilationFails("errC006.xsd");
    }

    /**
     * TEST :Primer Errata : E1-22 Error: R-117 Process contents for ur-type need to be lax
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errC007() throws Exception {
        checkSignature("errC007.xsd");
    }

    /**
     * Legacy test case: errC007.v
     */
    @Test
    @Tag("positive")
    public void errC007_document() throws Exception {
        validDocument("errC007.xsd", "errC007.xml", "errc007-errC007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errC007_validationCheck() throws Exception {
        validationCheck("errC007.xsd", "errC007.xml");
    }

    /**
     * TEST :Primer Errata : Errata E1-21 - processContents of restriction must be identical or stronger than that of
     * base,xs:any
     */
    @Test
    @Tag("negative")
    public void errC008() {
        assertCompilationFails("errC008.xsd");
    }

    /**
     * TEST :Primer Errata : Errata E1-21 - processContents of restriction must be identical or stronger than that of
     * base,xs:anyAttribute
     */
    @Test
    @Tag("negative")
    public void errC009() {
        assertCompilationFails("errC009.xsd");
    }

    /**
     * TEST :Primer Errata : E2-27 Error: test that nonPositiveIntegers support a '+' on zero
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errE001() throws Exception {
        checkSignature("errE001.xsd");
    }

    /**
     * Legacy test case: errE001.v
     */
    @Test
    @Tag("positive")
    public void errE001_document() throws Exception {
        validDocument("errE001.xsd", "errE001.xml", "erre001-errE001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errE001_validationCheck() throws Exception {
        validationCheck("errE001.xsd", "errE001.xml");
    }

    /**
     * TEST :Primer Errata : E2-27 Error: test that nonNegativeIntegers support a '-' on zero
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errE002() throws Exception {
        checkSignature("errE002.xsd");
    }

    /**
     * Legacy test case: errE002.v
     */
    @Test
    @Tag("positive")
    public void errE002_document() throws Exception {
        validDocument("errE002.xsd", "errE002.xml", "erre002-errE002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errE002_validationCheck() throws Exception {
        validationCheck("errE002.xsd", "errE002.xml");
    }

    /**
     * TEST :Primer Errata : E2-25 Error: test support for the new language pattern ([a-zA-Z]{1,8})-([a-zA-Z0-9]{1,8})*
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errE003() throws Exception {
        checkSignature("errE003.xsd");
    }

    /**
     * Legacy test case: errE003.v
     */
    @Test
    @Tag("positive")
    public void errE003_document() throws Exception {
        validDocument("errE003.xsd", "errE003.xml", "erre003-errE003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errE003_validationCheck() throws Exception {
        validationCheck("errE003.xsd", "errE003.xml");
    }

    /**
     * TEST :Primer Errata : E2-24 Error: test that absent 'T' is enforced when no time elements are present
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errE004() throws Exception {
        checkSignature("errE004.xsd");
    }

    /**
     * TEST :Primer Errata : E2-22 Clarification: test date, gYearMonth, gMonthDay, gDay, gMonth and gYear permit an
     * optional, trailing time zone specification.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errE006() throws Exception {
        checkSignature("errE006.xsd");
    }

    /**
     * Legacy test case: errE006.v
     */
    @Test
    @Tag("positive")
    public void errE006_document() throws Exception {
        validDocument("errE006.xsd", "errE006.xml", "erre006-errE006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errE006_validationCheck() throws Exception {
        validationCheck("errE006.xsd", "errE006.xml");
    }

    /**
     * TEST :Primer Errata : E2-17 Error: Do not allow carriage return in token values
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errE008() throws Exception {
        checkSignature("errE008.xsd");
    }

    /**
     * Legacy test case: errE008.v
     */
    @Test
    @Tag("positive")
    public void errE008_document() throws Exception {
        validDocument("errE008.xsd", "errE008.xml", "erre008-errE008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void errE008_validationCheck() throws Exception {
        validationCheck("errE008.xsd", "errE008.xml");
    }

    /**
     * TEST :Primer Errata : Errata E2-35: length facet is now allowed with either minLength or maxLength if they are
     * specified in different derivation steps
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void errF001() throws Exception {
        checkSignature("errF001.xsd");
    }
}
