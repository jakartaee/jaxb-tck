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

package ee.jakarta.tck.xml.bind.xmlschema.msData.regex;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/regex/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-2-20041028/datatypes.html#regexs">regexs</a>
 */
public class ReI_2Test extends MultiSchemaTestSupport {

    public ReI_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\(', value='(', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI42() throws Exception {
        checkSignature("reI42.xsd");
    }

    /**
     * Legacy test case: reI42.v
     */
    @Test
    @Tag("positive")
    public void reI42_document() throws Exception {
        validDocument("reI42.xsd", "reI42.xml", "rei42-reI42.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI42_validationCheck() throws Exception {
        validationCheck("reI42.xsd", "reI42.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\)', value=')', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI43() throws Exception {
        checkSignature("reI43.xsd");
    }

    /**
     * Legacy test case: reI43.v
     */
    @Test
    @Tag("positive")
    public void reI43_document() throws Exception {
        validDocument("reI43.xsd", "reI43.xml", "rei43-reI43.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI43_validationCheck() throws Exception {
        validationCheck("reI43.xsd", "reI43.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\[', value='[', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI44() throws Exception {
        checkSignature("reI44.xsd");
    }

    /**
     * Legacy test case: reI44.v
     */
    @Test
    @Tag("positive")
    public void reI44_document() throws Exception {
        validDocument("reI44.xsd", "reI44.xml", "rei44-reI44.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI44_validationCheck() throws Exception {
        validationCheck("reI44.xsd", "reI44.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\]', value=']', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI45() throws Exception {
        checkSignature("reI45.xsd");
    }

    /**
     * Legacy test case: reI45.v
     */
    @Test
    @Tag("positive")
    public void reI45_document() throws Exception {
        validDocument("reI45.xsd", "reI45.xml", "rei45-reI45.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI45_validationCheck() throws Exception {
        validationCheck("reI45.xsd", "reI45.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\n\\\r\|\t\.\-\^\?\*\+\{\}\(\)\[\]', value=' \ | .-^?*+{}()[',
     * type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI47() throws Exception {
        checkSignature("reI47.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\n\\\r\|\t\.\-\^\?\*\+\{\}\(\)\[\]', value='\ | .-^?*+{}()[]',
     * type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI48() throws Exception {
        checkSignature("reI48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\n\\\r\|\t\.\-\^\?\*\+\{\}\(\)\[\]', value=' \ | -^?*+{}()[]',
     * type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI49() throws Exception {
        checkSignature("reI49.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\n\na\n\nb\n\n', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI51() throws Exception {
        checkSignature("reI51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\n\na\n\nb\n\n', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI52() throws Exception {
        checkSignature("reI52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\n\na\n\nb\n\n', value=' a ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI53() throws Exception {
        checkSignature("reI53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\n\na\n\nb\n\n', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI54() throws Exception {
        checkSignature("reI54.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\r\ra\r\rb\r\r', value=' a b ', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI55() throws Exception {
        checkSignature("reI55.xsd");
    }

    /**
     * Legacy test case: reI55.v
     */
    @Test
    @Tag("positive")
    public void reI55_document() throws Exception {
        validDocument("reI55.xsd", "reI55.xml", "rei55-reI55.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI55_validationCheck() throws Exception {
        validationCheck("reI55.xsd", "reI55.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\r\ra\r\rb\r\r', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI56() throws Exception {
        checkSignature("reI56.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\r\ra\r\rb\r\r', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI57() throws Exception {
        checkSignature("reI57.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\r\ra\r\rb\r\r', value=' a ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI58() throws Exception {
        checkSignature("reI58.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\r\ra\r\rb\r\r', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI59() throws Exception {
        checkSignature("reI59.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\t\ta\t\tb\t\t', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI61() throws Exception {
        checkSignature("reI61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\t\ta\t\tb\t\t', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI62() throws Exception {
        checkSignature("reI62.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\t\ta\t\tb\t\t', value=' a ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI63() throws Exception {
        checkSignature("reI63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\t\ta\t\tb\t\t', value=' a b ', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI64() throws Exception {
        checkSignature("reI64.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a\r\nb', value='a b', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI65() throws Exception {
        checkSignature("reI65.xsd");
    }

    /**
     * Legacy test case: reI65.v
     */
    @Test
    @Tag("positive")
    public void reI65_document() throws Exception {
        validDocument("reI65.xsd", "reI65.xml", "rei65-reI65.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI65_validationCheck() throws Exception {
        validationCheck("reI65.xsd", "reI65.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\n\ra\n\rb', value=' a b', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI67() throws Exception {
        checkSignature("reI67.xsd");
    }

    /**
     * Legacy test case: reI67.v
     */
    @Test
    @Tag("positive")
    public void reI67_document() throws Exception {
        validDocument("reI67.xsd", "reI67.xml", "rei67-reI67.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI67_validationCheck() throws Exception {
        validationCheck("reI67.xsd", "reI67.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\ta\tb\tc\t', value=' a b c ', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI69() throws Exception {
        checkSignature("reI69.xsd");
    }

    /**
     * Legacy test case: reI69.v
     */
    @Test
    @Tag("positive")
    public void reI69_document() throws Exception {
        validDocument("reI69.xsd", "reI69.xml", "rei69-reI69.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI69_validationCheck() throws Exception {
        validationCheck("reI69.xsd", "reI69.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\na\nb\nc\n', value=' a b c ', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI71() throws Exception {
        checkSignature("reI71.xsd");
    }

    /**
     * Legacy test case: reI71.v
     */
    @Test
    @Tag("positive")
    public void reI71_document() throws Exception {
        validDocument("reI71.xsd", "reI71.xml", "rei71-reI71.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI71_validationCheck() throws Exception {
        validationCheck("reI71.xsd", "reI71.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(\t|\s)a(\r\n|\r|\n|\s)+(\s|\t)b(\s|\r\n|\r|\n)*', value=' a b',
     * type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI72() throws Exception {
        checkSignature("reI72.xsd");
    }

    /**
     * Legacy test case: reI72.v
     */
    @Test
    @Tag("positive")
    public void reI72_document() throws Exception {
        validDocument("reI72.xsd", "reI72.xml", "rei72-reI72.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI72_validationCheck() throws Exception {
        validationCheck("reI72.xsd", "reI72.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(\t|\s)a(\r\n|\r|\n|\s)+(\s|\t)b(\s|\r\n|\r|\n)*', value=' a b',
     * type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI73() throws Exception {
        checkSignature("reI73.xsd");
    }

    /**
     * Legacy test case: reI73.v
     */
    @Test
    @Tag("positive")
    public void reI73_document() throws Exception {
        validDocument("reI73.xsd", "reI73.xml", "rei73-reI73.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI73_validationCheck() throws Exception {
        validationCheck("reI73.xsd", "reI73.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(\t|\s)a(\r\n|\r|\n|\s)+(\s|\t)b(\s|\r\n|\r|\n)*', value=' a b ',
     * type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI74() throws Exception {
        checkSignature("reI74.xsd");
    }

    /**
     * Legacy test case: reI74.v
     */
    @Test
    @Tag("positive")
    public void reI74_document() throws Exception {
        validDocument("reI74.xsd", "reI74.xml", "rei74-reI74.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI74_validationCheck() throws Exception {
        validationCheck("reI74.xsd", "reI74.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(\t|\s)a(\r\n|\r|\n|\s)+(\s|\t)b(\s|\r\n|\r|\n)*', value=' a b',
     * type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI75() throws Exception {
        checkSignature("reI75.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(\t|\s)a(\r\n|\r|\n|\s)+(\s|\t)b(\s|\r\n|\r|\n)*', value=' a b ',
     * type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI76() throws Exception {
        checkSignature("reI76.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(\t|\s)a(\r\n|\r|\n|\s)+(\s|\t)b(\s|\r\n|\r|\n)*', value=' a b',
     * type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI77() throws Exception {
        checkSignature("reI77.xsd");
    }

    /**
     * Legacy test case: reI77.v
     */
    @Test
    @Tag("positive")
    public void reI77_document() throws Exception {
        validDocument("reI77.xsd", "reI77.xml", "rei77-reI77.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI77_validationCheck() throws Exception {
        validationCheck("reI77.xsd", "reI77.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\c', value='\c', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI78() throws Exception {
        checkSignature("reI78.xsd");
    }

    /**
     * Legacy test case: reI78.v
     */
    @Test
    @Tag("positive")
    public void reI78_document() throws Exception {
        validDocument("reI78.xsd", "reI78.xml", "rei78-reI78.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI78_validationCheck() throws Exception {
        validationCheck("reI78.xsd", "reI78.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\c', value='\p{_xmlC}', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI79() throws Exception {
        checkSignature("reI79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a\*]*', value='a**', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI8() throws Exception {
        checkSignature("reI8.xsd");
    }

    /**
     * Legacy test case: reI8.v
     */
    @Test
    @Tag("positive")
    public void reI8_document() throws Exception {
        validDocument("reI8.xsd", "reI8.xml", "rei8-reI8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI8_validationCheck() throws Exception {
        validationCheck("reI8.xsd", "reI8.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\c', value='\\c', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI80() throws Exception {
        checkSignature("reI79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\c', value='\\', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI81() throws Exception {
        checkSignature("reI79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern="\\.,\\s,\\S,\\i,\\I,\\c,\\C,\\d,\\D,\\w,\\W",
     * value='\.,\s,\S,\i,\I,\c,\C,\d,\D,\w,\W', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI82() throws Exception {
        checkSignature("reI82.xsd");
    }

    /**
     * Legacy test case: reI82.v
     */
    @Test
    @Tag("positive")
    public void reI82_document() throws Exception {
        validDocument("reI82.xsd", "reI82.xml", "rei82-reI82.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI82_validationCheck() throws Exception {
        validationCheck("reI82.xsd", "reI82.xml");
    }

    /**
     * TEST :branch : base='string',pattern="\\.*,\\s*,\\S*,\\i*,\\I?,\\c+,\\C+,\\d{0,3},\\D{1,1000},\\w*,\\W*",
     * value='\.,\s,\S,\i,\I,\c,\C,\d,\D,\w,\W', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI83() throws Exception {
        checkSignature("reI83.xsd");
    }

    /**
     * Legacy test case: reI83.v
     */
    @Test
    @Tag("positive")
    public void reI83_document() throws Exception {
        validDocument("reI83.xsd", "reI83.xml", "rei83-reI83.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI83_validationCheck() throws Exception {
        validationCheck("reI83.xsd", "reI83.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a\*]*', value='aa*', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI9() throws Exception {
        checkSignature("reI9.xsd");
    }

    /**
     * Legacy test case: reI9.v
     */
    @Test
    @Tag("positive")
    public void reI9_document() throws Exception {
        validDocument("reI9.xsd", "reI9.xml", "rei9-reI9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI9_validationCheck() throws Exception {
        validationCheck("reI9.xsd", "reI9.xml");
    }
}
