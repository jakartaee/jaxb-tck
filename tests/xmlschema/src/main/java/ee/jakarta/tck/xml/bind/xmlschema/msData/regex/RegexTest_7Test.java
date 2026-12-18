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
public class RegexTest_7Test extends MultiSchemaTestSupport {

    public RegexTest_7Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_202
     */
    @Test
    @Tag("positive")
    public void RegexTest_202() {
        assertCompiles("RegexTest_202.xsd");
    }

    /**
     * Legacy test case: RegexTest_202.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_202_document() throws Exception {
        validDocument("RegexTest_202.xsd", "RegexTest_202.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_202_validationCheck() throws Exception {
        validationCheck("RegexTest_202.xsd", "RegexTest_202.xml");
    }

    /**
     * TEST :branch : RegexTest_203
     */
    @Test
    @Tag("positive")
    public void RegexTest_203() {
        assertCompiles("RegexTest_203.xsd");
    }

    /**
     * TEST :branch : RegexTest_204
     */
    @Test
    @Tag("positive")
    public void RegexTest_204() {
        assertCompiles("RegexTest_204.xsd");
    }

    /**
     * TEST :branch : RegexTest_205
     */
    @Test
    @Tag("positive")
    public void RegexTest_205() {
        assertCompiles("RegexTest_205.xsd");
    }

    /**
     * TEST :branch : RegexTest_206
     */
    @Test
    @Tag("positive")
    public void RegexTest_206() {
        assertCompiles("RegexTest_206.xsd");
    }

    /**
     * TEST :branch : RegexTest_207
     */
    @Test
    @Tag("positive")
    public void RegexTest_207() {
        assertCompiles("RegexTest_207.xsd");
    }

    /**
     * TEST :branch : RegexTest_208
     */
    @Test
    @Tag("positive")
    public void RegexTest_208() {
        assertCompiles("RegexTest_208.xsd");
    }

    /**
     * TEST :branch : RegexTest_209
     */
    @Test
    @Tag("positive")
    public void RegexTest_209() {
        assertCompiles("RegexTest_209.xsd");
    }

    /**
     * Legacy test case: RegexTest_209.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_209_document() throws Exception {
        validDocument("RegexTest_209.xsd", "RegexTest_209.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_209_validationCheck() throws Exception {
        validationCheck("RegexTest_209.xsd", "RegexTest_209.xml");
    }

    /**
     * TEST :branch : RegexTest_21
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_21() throws Exception {
        checkSignature("RegexTest_21.xsd");
    }

    /**
     * Legacy test case: RegexTest_21.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_21_document() throws Exception {
        validDocument("RegexTest_21.xsd", "RegexTest_21.xml", "regextest_21-RegexTest_21.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_21_validationCheck() throws Exception {
        validationCheck("RegexTest_21.xsd", "RegexTest_21.xml");
    }

    /**
     * TEST :branch : RegexTest_210
     */
    @Test
    @Tag("positive")
    public void RegexTest_210() {
        assertCompiles("RegexTest_210.xsd");
    }

    /**
     * Legacy test case: RegexTest_210.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_210_document() throws Exception {
        validDocument("RegexTest_210.xsd", "RegexTest_210.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_210_validationCheck() throws Exception {
        validationCheck("RegexTest_210.xsd", "RegexTest_210.xml");
    }

    /**
     * TEST :branch : RegexTest_211
     */
    @Test
    @Tag("positive")
    public void RegexTest_211() {
        assertCompiles("RegexTest_211.xsd");
    }

    /**
     * Legacy test case: RegexTest_211.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_211_document() throws Exception {
        validDocument("RegexTest_211.xsd", "RegexTest_211.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_211_validationCheck() throws Exception {
        validationCheck("RegexTest_211.xsd", "RegexTest_211.xml");
    }

    /**
     * TEST :branch : RegexTest_212
     */
    @Test
    @Tag("positive")
    public void RegexTest_212() {
        assertCompiles("RegexTest_212.xsd");
    }

    /**
     * TEST :branch : RegexTest_213
     */
    @Test
    @Tag("positive")
    public void RegexTest_213() {
        assertCompiles("RegexTest_213.xsd");
    }

    /**
     * TEST :branch : RegexTest_214
     */
    @Test
    @Tag("positive")
    public void RegexTest_214() {
        assertCompiles("RegexTest_214.xsd");
    }

    /**
     * TEST :branch : RegexTest_215
     */
    @Test
    @Tag("positive")
    public void RegexTest_215() {
        assertCompiles("RegexTest_215.xsd");
    }

    /**
     * TEST :branch : RegexTest_216
     */
    @Test
    @Tag("positive")
    public void RegexTest_216() {
        assertCompiles("RegexTest_216.xsd");
    }

    /**
     * TEST :branch : RegexTest_217
     */
    @Test
    @Tag("positive")
    public void RegexTest_217() {
        assertCompiles("RegexTest_217.xsd");
    }

    /**
     * TEST :branch : RegexTest_218
     */
    @Test
    @Tag("positive")
    public void RegexTest_218() {
        assertCompiles("RegexTest_218.xsd");
    }

    /**
     * TEST :branch : RegexTest_220
     */
    @Test
    @Tag("positive")
    public void RegexTest_220() {
        assertCompiles("RegexTest_220.xsd");
    }

    /**
     * TEST :branch : RegexTest_221
     */
    @Test
    @Tag("positive")
    public void RegexTest_221() {
        assertCompiles("RegexTest_221.xsd");
    }

    /**
     * TEST :branch : RegexTest_222
     */
    @Test
    @Tag("positive")
    public void RegexTest_222() {
        assertCompiles("RegexTest_222.xsd");
    }

    /**
     * TEST :branch : RegexTest_226
     */
    @Test
    @Tag("positive")
    public void RegexTest_226() {
        assertCompiles("RegexTest_226.xsd");
    }

    /**
     * TEST :branch : RegexTest_23
     */
    @Test
    @Tag("positive")
    public void RegexTest_23() {
        assertCompiles("RegexTest_23.xsd");
    }

    /**
     * TEST :branch : RegexTest_230
     */
    @Test
    @Tag("positive")
    public void RegexTest_230() {
        assertCompiles("RegexTest_230.xsd");
    }

    /**
     * TEST :branch : RegexTest_232
     */
    @Test
    @Tag("positive")
    public void RegexTest_232() {
        assertCompiles("RegexTest_232.xsd");
    }

    /**
     * TEST :branch : RegexTest_233
     */
    @Test
    @Tag("positive")
    public void RegexTest_233() {
        assertCompiles("RegexTest_233.xsd");
    }

    /**
     * TEST :branch : RegexTest_234
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_234() throws Exception {
        checkSignature("RegexTest_234.xsd");
    }

    /**
     * Legacy test case: RegexTest_234.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_234_document() throws Exception {
        validDocument("RegexTest_234.xsd", "RegexTest_234.xml", "regextest_234-RegexTest_234.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_234_validationCheck() throws Exception {
        validationCheck("RegexTest_234.xsd", "RegexTest_234.xml");
    }

    /**
     * TEST :branch : RegexTest_235
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_235() throws Exception {
        checkSignature("RegexTest_235.xsd");
    }

    /**
     * TEST :branch : RegexTest_236
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_236() throws Exception {
        checkSignature("RegexTest_236.xsd");
    }

    /**
     * TEST :branch : RegexTest_239
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_239() throws Exception {
        checkSignature("RegexTest_239.xsd");
    }

    /**
     * TEST :branch : RegexTest_24
     */
    @Test
    @Tag("positive")
    public void RegexTest_24() {
        assertCompiles("RegexTest_24.xsd");
    }

    /**
     * TEST :branch : RegexTest_25
     */
    @Test
    @Tag("positive")
    public void RegexTest_25() {
        assertCompiles("RegexTest_25.xsd");
    }

    /**
     * TEST :branch : RegexTest_250
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_250() throws Exception {
        checkSignature("RegexTest_250.xsd");
    }

    /**
     * TEST :branch : RegexTest_251
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_251() throws Exception {
        checkSignature("RegexTest_251.xsd");
    }

    /**
     * TEST :branch : RegexTest_252
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_252() throws Exception {
        checkSignature("RegexTest_252.xsd");
    }

    /**
     * TEST :branch : RegexTest_253
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_253() throws Exception {
        checkSignature("RegexTest_253.xsd");
    }

    /**
     * TEST :branch : RegexTest_254
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_254() throws Exception {
        checkSignature("RegexTest_254.xsd");
    }

    /**
     * TEST :branch : RegexTest_255
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_255() throws Exception {
        checkSignature("RegexTest_255.xsd");
    }

    /**
     * TEST :branch : RegexTest_259
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_259() throws Exception {
        checkSignature("RegexTest_259.xsd");
    }

    /**
     * Legacy test case: RegexTest_259.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_259_document() throws Exception {
        validDocument("RegexTest_259.xsd", "RegexTest_259.xml", "regextest_259-RegexTest_259.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_259_validationCheck() throws Exception {
        validationCheck("RegexTest_259.xsd", "RegexTest_259.xml");
    }

    /**
     * TEST :branch : RegexTest_26
     */
    @Test
    @Tag("positive")
    public void RegexTest_26() {
        assertCompiles("RegexTest_26.xsd");
    }

    /**
     * TEST :branch : RegexTest_260
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_260() throws Exception {
        checkSignature("RegexTest_260.xsd");
    }

    /**
     * Legacy test case: RegexTest_260.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_260_document() throws Exception {
        validDocument("RegexTest_260.xsd", "RegexTest_260.xml", "regextest_260-RegexTest_260.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_260_validationCheck() throws Exception {
        validationCheck("RegexTest_260.xsd", "RegexTest_260.xml");
    }

    /**
     * TEST :branch : RegexTest_261
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_261() throws Exception {
        checkSignature("RegexTest_261.xsd");
    }

    /**
     * Legacy test case: RegexTest_261.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_261_document() throws Exception {
        validDocument("RegexTest_261.xsd", "RegexTest_261.xml", "regextest_261-RegexTest_261.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_261_validationCheck() throws Exception {
        validationCheck("RegexTest_261.xsd", "RegexTest_261.xml");
    }

    /**
     * TEST :branch : RegexTest_262
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_262() throws Exception {
        checkSignature("RegexTest_262.xsd");
    }

    /**
     * Legacy test case: RegexTest_262.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_262_document() throws Exception {
        validDocument("RegexTest_262.xsd", "RegexTest_262.xml", "regextest_262-RegexTest_262.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_262_validationCheck() throws Exception {
        validationCheck("RegexTest_262.xsd", "RegexTest_262.xml");
    }

    /**
     * TEST :branch : RegexTest_263
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_263() throws Exception {
        checkSignature("RegexTest_263.xsd");
    }

    /**
     * Legacy test case: RegexTest_263.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_263_document() throws Exception {
        validDocument("RegexTest_263.xsd", "RegexTest_263.xml", "regextest_263-RegexTest_263.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_263_validationCheck() throws Exception {
        validationCheck("RegexTest_263.xsd", "RegexTest_263.xml");
    }

    /**
     * TEST :branch : RegexTest_264
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_264() throws Exception {
        checkSignature("RegexTest_264.xsd");
    }

    /**
     * Legacy test case: RegexTest_264.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_264_document() throws Exception {
        validDocument("RegexTest_264.xsd", "RegexTest_264.xml", "regextest_264-RegexTest_264.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_264_validationCheck() throws Exception {
        validationCheck("RegexTest_264.xsd", "RegexTest_264.xml");
    }

    /**
     * TEST :branch : RegexTest_267
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_267() throws Exception {
        checkSignature("RegexTest_267.xsd");
    }

    /**
     * TEST :branch : RegexTest_268
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_268() throws Exception {
        checkSignature("RegexTest_268.xsd");
    }

    /**
     * TEST :branch : RegexTest_269
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_269() throws Exception {
        checkSignature("RegexTest_269.xsd");
    }

    /**
     * TEST :branch : RegexTest_27
     */
    @Test
    @Tag("positive")
    public void RegexTest_27() {
        assertCompiles("RegexTest_27.xsd");
    }

    /**
     * TEST :branch : RegexTest_270
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_270() throws Exception {
        checkSignature("RegexTest_270.xsd");
    }

    /**
     * TEST :branch : RegexTest_271
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_271() throws Exception {
        checkSignature("RegexTest_271.xsd");
    }

    /**
     * TEST :branch : RegexTest_272
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_272() throws Exception {
        checkSignature("RegexTest_272.xsd");
    }

    /**
     * TEST :branch : RegexTest_273
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_273() throws Exception {
        checkSignature("RegexTest_273.xsd");
    }

    /**
     * TEST :branch : RegexTest_274
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_274() throws Exception {
        checkSignature("RegexTest_274.xsd");
    }

    /**
     * TEST :branch : RegexTest_275
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_275() throws Exception {
        checkSignature("RegexTest_275.xsd");
    }

    /**
     * TEST :branch : RegexTest_276
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_276() throws Exception {
        checkSignature("RegexTest_276.xsd");
    }

    /**
     * TEST :branch : RegexTest_277
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_277() throws Exception {
        checkSignature("RegexTest_277.xsd");
    }

    /**
     * TEST :branch : RegexTest_278
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_278() throws Exception {
        checkSignature("RegexTest_278.xsd");
    }

    /**
     * TEST :branch : RegexTest_279
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_279() throws Exception {
        checkSignature("RegexTest_279.xsd");
    }

    /**
     * TEST :branch : RegexTest_28
     */
    @Test
    @Tag("positive")
    public void RegexTest_28() {
        assertCompiles("RegexTest_28.xsd");
    }

    /**
     * TEST :branch : RegexTest_280
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_280() throws Exception {
        checkSignature("RegexTest_280.xsd");
    }

    /**
     * TEST :branch : RegexTest_281
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_281() throws Exception {
        checkSignature("RegexTest_281.xsd");
    }

    /**
     * TEST :branch : RegexTest_282
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_282() throws Exception {
        checkSignature("RegexTest_282.xsd");
    }

    /**
     * TEST :branch : RegexTest_283
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_283() throws Exception {
        checkSignature("RegexTest_283.xsd");
    }

    /**
     * TEST :branch : RegexTest_284
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_284() throws Exception {
        checkSignature("RegexTest_284.xsd");
    }

    /**
     * TEST :branch : RegexTest_285
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_285() throws Exception {
        checkSignature("RegexTest_285.xsd");
    }

    /**
     * TEST :branch : RegexTest_286
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_286() throws Exception {
        checkSignature("RegexTest_286.xsd");
    }

    /**
     * TEST :branch : RegexTest_294
     */
    @Test
    @Tag("positive")
    public void RegexTest_294() {
        assertCompiles("RegexTest_294.xsd");
    }

    /**
     * Legacy test case: RegexTest_294.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_294_document() throws Exception {
        validDocument("RegexTest_294.xsd", "RegexTest_294.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_294_validationCheck() throws Exception {
        validationCheck("RegexTest_294.xsd", "RegexTest_294.xml");
    }

    /**
     * TEST :branch : RegexTest_295
     */
    @Test
    @Tag("positive")
    public void RegexTest_295() {
        assertCompiles("RegexTest_295.xsd");
    }

    /**
     * Legacy test case: RegexTest_295.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_295_document() throws Exception {
        validDocument("RegexTest_295.xsd", "RegexTest_295.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_295_validationCheck() throws Exception {
        validationCheck("RegexTest_295.xsd", "RegexTest_295.xml");
    }

    /**
     * TEST :branch : RegexTest_299
     */
    @Test
    @Tag("positive")
    public void RegexTest_299() {
        assertCompiles("RegexTest_299.xsd");
    }

    /**
     * TEST :branch : RegexTest_3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_3() throws Exception {
        checkSignature("RegexTest_3.xsd");
    }

    /**
     * Legacy test case: RegexTest_3.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_3_document() throws Exception {
        validDocument("RegexTest_3.xsd", "RegexTest_3.xml", "regextest_3-RegexTest_3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_3_validationCheck() throws Exception {
        validationCheck("RegexTest_3.xsd", "RegexTest_3.xml");
    }
}
