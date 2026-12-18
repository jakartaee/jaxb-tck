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
public class ReC_2Test extends MultiSchemaTestSupport {

    public ReC_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='abacacac', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC45() throws Exception {
        checkSignature("reC45.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='abaca', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC46() throws Exception {
        checkSignature("reC46.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='abab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC47() throws Exception {
        checkSignature("reC47.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='abacabac', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC48() throws Exception {
        checkSignature("reC48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a\sb){0,2}', value='', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC49() throws Exception {
        checkSignature("reC49.xsd");
    }

    /**
     * Legacy test case: reC49.v
     */
    @Test
    @Tag("positive")
    public void reC49_document() throws Exception {
        validDocument("reC49.xsd", "reC49.xml", "rec49-reC49.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC49_validationCheck() throws Exception {
        validationCheck("reC49.xsd", "reC49.xml");
    }

    /**
     * TEST :branch : base='string', pattern='((ab){2})?', value='a', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC5() throws Exception {
        checkSignature("reC5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a\sb){0,2}', value='a b', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC50() throws Exception {
        checkSignature("reC50.xsd");
    }

    /**
     * Legacy test case: reC50.v
     */
    @Test
    @Tag("positive")
    public void reC50_document() throws Exception {
        validDocument("reC50.xsd", "reC50.xml", "rec50-reC50.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC50_validationCheck() throws Exception {
        validationCheck("reC50.xsd", "reC50.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a\sb){0,2}', value='a ba b', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC51() throws Exception {
        checkSignature("reC51.xsd");
    }

    /**
     * Legacy test case: reC51.v
     */
    @Test
    @Tag("positive")
    public void reC51_document() throws Exception {
        validDocument("reC51.xsd", "reC51.xml", "rec51-reC51.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC51_validationCheck() throws Exception {
        validationCheck("reC51.xsd", "reC51.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a\sb){0,2}', value='a ba ba b', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC52() throws Exception {
        checkSignature("reC52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a\sb){0,2}', value='ab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC53() throws Exception {
        checkSignature("reC53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a\sb){0,2}', value='a b a b', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC54() throws Exception {
        checkSignature("reC54.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a\sb){0,2}', value='a b', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC55() throws Exception {
        checkSignature("reC55.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='abab', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC56() throws Exception {
        checkSignature("reC56.xsd");
    }

    /**
     * Legacy test case: reC56.v
     */
    @Test
    @Tag("positive")
    public void reC56_document() throws Exception {
        validDocument("reC56.xsd", "reC56.xml", "rec56-reC56.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC56_validationCheck() throws Exception {
        validationCheck("reC56.xsd", "reC56.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='ababab', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC57() throws Exception {
        checkSignature("reC57.xsd");
    }

    /**
     * Legacy test case: reC57.v
     */
    @Test
    @Tag("positive")
    public void reC57_document() throws Exception {
        validDocument("reC57.xsd", "reC57.xml", "rec57-reC57.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC57_validationCheck() throws Exception {
        validationCheck("reC57.xsd", "reC57.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}',
     * value='ababababababababababababababababababababababababababababababababab', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC58() throws Exception {
        checkSignature("reC58.xsd");
    }

    /**
     * Legacy test case: reC58.v
     */
    @Test
    @Tag("positive")
    public void reC58_document() throws Exception {
        validDocument("reC58.xsd", "reC58.xml", "rec58-reC58.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC58_validationCheck() throws Exception {
        validationCheck("reC58.xsd", "reC58.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='ab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC59() throws Exception {
        checkSignature("reC59.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab){2})?', value='ab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC6() throws Exception {
        checkSignature("reC6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='ababa', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC60() throws Exception {
        checkSignature("reC60.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='ababaa', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC61() throws Exception {
        checkSignature("reC61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='ababababa', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC62() throws Exception {
        checkSignature("reC62.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='abab abab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC63() throws Exception {
        checkSignature("reC63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2,}', value='', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC64() throws Exception {
        checkSignature("reC64.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{,2}', value='', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    public void reC65() {
        assertCompiles("reC65.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{,2}', value='a', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    public void reC66() {
        assertCompiles("reC66.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{,2}', value='aa', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    public void reC67() {
        assertCompiles("reC67.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{,2}', value='aaa', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    public void reC68() {
        assertCompiles("reC68.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(ab){2,0}', value='', type='error', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("negative")
    public void reC69() {
        assertCompilationFails("reC69.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab){2})?', value='ababa', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC7() throws Exception {
        checkSignature("reC7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{0,0}', value='', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC70() throws Exception {
        checkSignature("reC70.xsd");
    }

    /**
     * Legacy test case: reC70.v
     */
    @Test
    @Tag("positive")
    public void reC70_document() throws Exception {
        validDocument("reC70.xsd", "reC70.xml", "rec70-reC70.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC70_validationCheck() throws Exception {
        validationCheck("reC70.xsd", "reC70.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab{0,0}', value='a', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC71() throws Exception {
        checkSignature("reC71.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{0,0}', value='ab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC72() throws Exception {
        checkSignature("reC72.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='abcc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC73() throws Exception {
        checkSignature("reC73.xsd");
    }

    /**
     * Legacy test case: reC73.v
     */
    @Test
    @Tag("positive")
    public void reC73_document() throws Exception {
        validDocument("reC73.xsd", "reC73.xml", "rec73-reC73.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC73_validationCheck() throws Exception {
        validationCheck("reC73.xsd", "reC73.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='abccc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC74() throws Exception {
        checkSignature("reC74.xsd");
    }

    /**
     * Legacy test case: reC74.v
     */
    @Test
    @Tag("positive")
    public void reC74_document() throws Exception {
        validDocument("reC74.xsd", "reC74.xml", "rec74-reC74.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC74_validationCheck() throws Exception {
        validationCheck("reC74.xsd", "reC74.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='abbcc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC75() throws Exception {
        checkSignature("reC75.xsd");
    }

    /**
     * Legacy test case: reC75.v
     */
    @Test
    @Tag("positive")
    public void reC75_document() throws Exception {
        validDocument("reC75.xsd", "reC75.xml", "rec75-reC75.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC75_validationCheck() throws Exception {
        validationCheck("reC75.xsd", "reC75.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='abbccc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC76() throws Exception {
        checkSignature("reC76.xsd");
    }

    /**
     * Legacy test case: reC76.v
     */
    @Test
    @Tag("positive")
    public void reC76_document() throws Exception {
        validDocument("reC76.xsd", "reC76.xml", "rec76-reC76.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC76_validationCheck() throws Exception {
        validationCheck("reC76.xsd", "reC76.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='bbcc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC77() throws Exception {
        checkSignature("reC77.xsd");
    }

    /**
     * Legacy test case: reC77.v
     */
    @Test
    @Tag("positive")
    public void reC77_document() throws Exception {
        validDocument("reC77.xsd", "reC77.xml", "rec77-reC77.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC77_validationCheck() throws Exception {
        validationCheck("reC77.xsd", "reC77.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='bbccc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC78() throws Exception {
        checkSignature("reC78.xsd");
    }

    /**
     * Legacy test case: reC78.v
     */
    @Test
    @Tag("positive")
    public void reC78_document() throws Exception {
        validDocument("reC78.xsd", "reC78.xml", "rec78-reC78.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC78_validationCheck() throws Exception {
        validationCheck("reC78.xsd", "reC78.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='aabcc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC79() throws Exception {
        checkSignature("reC79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab){2})?', value='abababab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC8() throws Exception {
        checkSignature("reC8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='bbbcc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC80() throws Exception {
        checkSignature("reC80.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='acc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC81() throws Exception {
        checkSignature("reC81.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='aabcc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC82() throws Exception {
        checkSignature("reC82.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='abbc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC83() throws Exception {
        checkSignature("reC83.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0,1}b{1,2}c{2,3}', value='abbcccc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC84() throws Exception {
        checkSignature("reC84.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})+', value='aa', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC9() throws Exception {
        checkSignature("reC9.xsd");
    }

    /**
     * Legacy test case: reC9.v
     */
    @Test
    @Tag("positive")
    public void reC9_document() throws Exception {
        validDocument("reC9.xsd", "reC9.xml", "rec9-reC9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC9_validationCheck() throws Exception {
        validationCheck("reC9.xsd", "reC9.xml");
    }
}
