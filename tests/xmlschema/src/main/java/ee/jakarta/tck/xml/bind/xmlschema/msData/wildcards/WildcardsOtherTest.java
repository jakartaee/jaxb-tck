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

package ee.jakarta.tck.xml.bind.xmlschema.msData.wildcards;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/wildcards/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Wildcards">Wildcards</a>
 */
public class WildcardsOtherTest extends MultiSchemaTestSupport {

    public WildcardsOtherTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : ANY with ID="foo25"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildA001() throws Exception {
        checkSignature("wildA001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with ID="_foo-2.5"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildA002() throws Exception {
        checkSignature("wildA002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with ID="25"
     */
    @Test
    @Tag("negative")
    public void wildA003() {
        assertCompilationFails("wildA003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with ID="0"
     */
    @Test
    @Tag("negative")
    public void wildA004() {
        assertCompilationFails("wildA004.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with ID="1"
     */
    @Test
    @Tag("negative")
    public void wildA005() {
        assertCompilationFails("wildA005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with ID="foo:bar"
     */
    @Test
    @Tag("negative")
    public void wildA006() {
        assertCompilationFails("wildA006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with ID=":bar"
     */
    @Test
    @Tag("negative")
    public void wildA007() {
        assertCompilationFails("wildA007.xsd");
    }

    /**
     * TEST :Syntax Validation - any : Duplicate ID="foo25" where foo25 is already exists
     */
    @Test
    @Tag("negative")
    public void wildA008() {
        assertCompilationFails("wildA008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with maxOccurs="10"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB010() throws Exception {
        checkSignature("wildB010.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with maxOccurs="32767"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB011() throws Exception {
        checkSignature("wildB011.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with maxOccurs="unbounded"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB012() throws Exception {
        checkSignature("wildB012.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with maxOccurs="010"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB013() throws Exception {
        checkSignature("wildB013.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with maxOccurs=""
     */
    @Test
    @Tag("negative")
    public void wildB014() {
        assertCompilationFails("wildB014.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with maxOccurs="-1"
     */
    @Test
    @Tag("negative")
    public void wildB015() {
        assertCompilationFails("wildB015.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with maxOccurs="Unbounded"
     */
    @Test
    @Tag("negative")
    public void wildB016() {
        assertCompilationFails("wildB016.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="0"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB017() throws Exception {
        checkSignature("wildB017.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="10"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB018() throws Exception {
        checkSignature("wildB018.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="32767"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB019() throws Exception {
        checkSignature("wildB019.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="unbounded"
     */
    @Test
    @Tag("negative")
    public void wildB020() {
        assertCompilationFails("wildB020.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="010"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB021() throws Exception {
        checkSignature("wildB021.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs=""
     */
    @Test
    @Tag("negative")
    public void wildB022() {
        assertCompilationFails("wildB022.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="-1"
     */
    @Test
    @Tag("negative")
    public void wildB023() {
        assertCompilationFails("wildB023.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="Unbounded"
     */
    @Test
    @Tag("negative")
    public void wildB024() {
        assertCompilationFails("wildB024.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="0" maxOccurs="0"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB025() throws Exception {
        checkSignature("wildB025.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="1" maxOccurs="2"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB026() throws Exception {
        checkSignature("wildB026.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="2" maxOccurs="1"
     */
    @Test
    @Tag("negative")
    public void wildB027() {
        assertCompilationFails("wildB027.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="unbounded" maxOccurs="unbounded"
     */
    @Test
    @Tag("negative")
    public void wildB028() {
        assertCompilationFails("wildB028.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with minOccurs="0" maxOccurs="9"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildB029() throws Exception {
        checkSignature("wildB029.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents =
     */
    @Test
    @Tag("negative")
    public void wildD071() {
        assertCompilationFails("wildD071.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = lax
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildD072() throws Exception {
        checkSignature("wildD072.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = skip
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildD073() throws Exception {
        checkSignature("wildD073.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = strict
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildD074() throws Exception {
        checkSignature("wildD074.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = lax skip
     */
    @Test
    @Tag("negative")
    public void wildD075() {
        assertCompilationFails("wildD075.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = lax strict
     */
    @Test
    @Tag("negative")
    public void wildD076() {
        assertCompilationFails("wildD076.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = skip strict
     */
    @Test
    @Tag("negative")
    public void wildD077() {
        assertCompilationFails("wildD077.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = lax skip strict
     */
    @Test
    @Tag("negative")
    public void wildD078() {
        assertCompilationFails("wildD078.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with processContents = all
     */
    @Test
    @Tag("negative")
    public void wildD079() {
        assertCompilationFails("wildD079.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with an annotation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildE001() throws Exception {
        checkSignature("wildE001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with two annotations
     */
    @Test
    @Tag("negative")
    public void wildE002() {
        assertCompilationFails("wildE002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF001() throws Exception {
        checkSignature("wildF001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF002() throws Exception {
        checkSignature("wildF002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF003() throws Exception {
        checkSignature("wildF003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##targetNamespace and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF004() throws Exception {
        checkSignature("wildF004.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://foobar and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF005() throws Exception {
        checkSignature("wildF005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF006() {
        assertCompilationFails("wildF006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##local and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF007() {
        assertCompilationFails("wildF007.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF008() {
        assertCompilationFails("wildF008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other ##local and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF009() {
        assertCompilationFails("wildF009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF010() {
        assertCompilationFails("wildF010.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF011() throws Exception {
        checkSignature("wildF011.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other ##local and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF012() {
        assertCompilationFails("wildF012.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF013() {
        assertCompilationFails("wildF013.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##local ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF014() {
        assertCompilationFails("wildF014.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other ##local ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF015() {
        assertCompilationFails("wildF015.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any http://foobar and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF016() {
        assertCompilationFails("wildF016.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF017() throws Exception {
        checkSignature("wildF017.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildF018() {
        assertCompilationFails("wildF018.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##targetNamespace http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF019() throws Exception {
        checkSignature("wildF019.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local ##targetNamespace http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildF020() throws Exception {
        checkSignature("wildF020.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with ID="foo25"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildJ001() throws Exception {
        checkSignature("wildJ001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with ID="_foo-2.5"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildJ002() throws Exception {
        checkSignature("wildJ002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with ID="25"
     */
    @Test
    @Tag("negative")
    public void wildJ003() {
        assertCompilationFails("wildJ003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with ID="0"
     */
    @Test
    @Tag("negative")
    public void wildJ004() {
        assertCompilationFails("wildJ004.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with ID="1"
     */
    @Test
    @Tag("negative")
    public void wildJ005() {
        assertCompilationFails("wildJ005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with ID="foo:bar"
     */
    @Test
    @Tag("negative")
    public void wildJ006() {
        assertCompilationFails("wildJ006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with ID=":bar"
     */
    @Test
    @Tag("negative")
    public void wildJ007() {
        assertCompilationFails("wildJ007.xsd");
    }

    /**
     * TEST :Syntax Validation - any : Duplicate ID="foo25" where foo25 is already exists
     */
    @Test
    @Tag("negative")
    public void wildJ008() {
        assertCompilationFails("wildJ008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents =
     */
    @Test
    @Tag("negative")
    public void wildL001() {
        assertCompilationFails("wildL001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = lax
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildL002() throws Exception {
        checkSignature("wildL002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = skip
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildL003() throws Exception {
        checkSignature("wildL003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = strict
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildL004() throws Exception {
        checkSignature("wildL004.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = lax skip
     */
    @Test
    @Tag("negative")
    public void wildL005() {
        assertCompilationFails("wildL005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = lax strict
     */
    @Test
    @Tag("negative")
    public void wildL006() {
        assertCompilationFails("wildL006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = skip strict
     */
    @Test
    @Tag("negative")
    public void wildL007() {
        assertCompilationFails("wildL007.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = lax skip strict
     */
    @Test
    @Tag("negative")
    public void wildL008() {
        assertCompilationFails("wildL008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with processContents = all
     */
    @Test
    @Tag("negative")
    public void wildL009() {
        assertCompilationFails("wildL009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with an annotation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildM001() throws Exception {
        checkSignature("wildM001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with two annotations
     */
    @Test
    @Tag("negative")
    public void wildM002() {
        assertCompilationFails("wildM002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN001() {
        assertCompilationFails("wildN001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN002() throws Exception {
        checkSignature("wildN002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other and schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN003() throws Exception {
        checkSignature("wildN003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN004() throws Exception {
        checkSignature("wildN004.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN005() throws Exception {
        checkSignature("wildN005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN006() {
        assertCompilationFails("wildN006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##local and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN007() {
        assertCompilationFails("wildN007.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN008() {
        assertCompilationFails("wildN008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other ##local and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN009() {
        assertCompilationFails("wildN009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN010() {
        assertCompilationFails("wildN010.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN011() throws Exception {
        checkSignature("wildN011.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other ##local and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN012() {
        assertCompilationFails("wildN012.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN013() {
        assertCompilationFails("wildN013.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##local ##targetNamespace and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN014() {
        assertCompilationFails("wildN014.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other ##local ##targetNamespace and
     * schema targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN015() {
        assertCompilationFails("wildN015.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN016() {
        assertCompilationFails("wildN016.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN017() throws Exception {
        checkSignature("wildN017.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("negative")
    public void wildN018() {
        assertCompilationFails("wildN018.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##targetNamespace http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN019() throws Exception {
        checkSignature("wildN019.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local ##targetNamespace http://foobar and schema
     * targetNamespace="http://foobar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildN020() throws Exception {
        checkSignature("wildN020.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ processContents=strict and namespace=##targetNamespace) with
     * schema targetNamespace=http://foobar, attribute declared and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildP001() throws Exception {
        checkSignature("wildP001.xsd");
    }

    /**
     * Legacy test case: wildP001.v
     */
    @Test
    @Tag("positive")
    public void wildP001_document() throws Exception {
        validDocument("wildP001.xsd", "wildP001.xml", "wildp001-wildP001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildP001_validationCheck() throws Exception {
        validationCheck("wildP001.xsd", "wildP001.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ processContents=strict and namespace=##targetNamespace) with
     * schema targetNamespace=http://foobar, attribute not declared and instance document has attributes from
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildP002() throws Exception {
        checkSignature("wildP002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ processContents=lax and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar, attribute declared and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildP003() throws Exception {
        checkSignature("wildP003.xsd");
    }

    /**
     * Legacy test case: wildP003.v
     */
    @Test
    @Tag("positive")
    public void wildP003_document() throws Exception {
        validDocument("wildP003.xsd", "wildP003.xml", "wildp003-wildP003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildP003_validationCheck() throws Exception {
        validationCheck("wildP003.xsd", "wildP003.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ processContents=lax and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar, attribute not declared and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildP004() throws Exception {
        checkSignature("wildP004.xsd");
    }

    /**
     * Legacy test case: wildP004.v
     */
    @Test
    @Tag("positive")
    public void wildP004_document() throws Exception {
        validDocument("wildP004.xsd", "wildP004.xml", "wildp004-wildP004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildP004_validationCheck() throws Exception {
        validationCheck("wildP004.xsd", "wildP004.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ processContents=skip and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar, attribute declared and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildP005() throws Exception {
        checkSignature("wildP005.xsd");
    }

    /**
     * Legacy test case: wildP005.v
     */
    @Test
    @Tag("positive")
    public void wildP005_document() throws Exception {
        validDocument("wildP005.xsd", "wildP005.xml", "wildp005-wildP005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildP005_validationCheck() throws Exception {
        validationCheck("wildP005.xsd", "wildP005.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ processContents=skip and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar, attribute not declared and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildP006() throws Exception {
        checkSignature("wildP006.xsd");
    }

    /**
     * Legacy test case: wildP006.v
     */
    @Test
    @Tag("positive")
    public void wildP006_document() throws Exception {
        validDocument("wildP006.xsd", "wildP006.xml", "wildp006-wildP006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildP006_validationCheck() throws Exception {
        validationCheck("wildP006.xsd", "wildP006.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute declared twice
     */
    @Test
    @Tag("negative")
    public void wildQ001() {
        assertCompilationFails("wildQ001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (minoccurs=2)
     */
    @Test
    @Tag("negative")
    public void wildQ002() {
        assertCompilationFails("wildQ002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (maxoccurs=2)
     */
    @Test
    @Tag("negative")
    public void wildQ003() {
        assertCompilationFails("wildQ003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (minoccurs=2, maxoccurs=unbounded)
     */
    @Test
    @Tag("negative")
    public void wildQ004() {
        assertCompilationFails("wildQ004.xsd");
    }
}
