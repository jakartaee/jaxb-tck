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
public class RegexTest_8Test extends MultiSchemaTestSupport {

    public RegexTest_8Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_30
     */
    @Test
    @Tag("positive")
    public void RegexTest_30() {
        assertCompiles("RegexTest_30.xsd");
    }

    /**
     * Legacy test case: RegexTest_30.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_30_document() throws Exception {
        validDocument("RegexTest_30.xsd", "RegexTest_30.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_30_validationCheck() throws Exception {
        validationCheck("RegexTest_30.xsd", "RegexTest_30.xml");
    }

    /**
     * TEST :branch : RegexTest_300
     */
    @Test
    @Tag("positive")
    public void RegexTest_300() {
        assertCompiles("RegexTest_300.xsd");
    }

    /**
     * TEST :branch : RegexTest_301
     */
    @Test
    @Tag("positive")
    public void RegexTest_301() {
        assertCompiles("RegexTest_301.xsd");
    }

    /**
     * TEST :branch : RegexTest_302
     */
    @Test
    @Tag("positive")
    public void RegexTest_302() {
        assertCompiles("RegexTest_302.xsd");
    }

    /**
     * TEST :branch : RegexTest_303
     */
    @Test
    @Tag("positive")
    public void RegexTest_303() {
        assertCompiles("RegexTest_303.xsd");
    }

    /**
     * TEST :branch : RegexTest_304
     */
    @Test
    @Tag("positive")
    public void RegexTest_304() {
        assertCompiles("RegexTest_304.xsd");
    }

    /**
     * TEST :branch : RegexTest_305
     */
    @Test
    @Tag("positive")
    public void RegexTest_305() {
        assertCompiles("RegexTest_305.xsd");
    }

    /**
     * TEST :branch : RegexTest_306
     */
    @Test
    @Tag("positive")
    public void RegexTest_306() {
        assertCompiles("RegexTest_306.xsd");
    }

    /**
     * TEST :branch : RegexTest_307
     */
    @Test
    @Tag("positive")
    public void RegexTest_307() {
        assertCompiles("RegexTest_307.xsd");
    }

    /**
     * TEST :branch : RegexTest_308
     */
    @Test
    @Tag("positive")
    public void RegexTest_308() {
        assertCompiles("RegexTest_308.xsd");
    }

    /**
     * TEST :branch : RegexTest_309
     */
    @Test
    @Tag("positive")
    public void RegexTest_309() {
        assertCompiles("RegexTest_309.xsd");
    }

    /**
     * TEST :branch : RegexTest_310
     */
    @Test
    @Tag("positive")
    public void RegexTest_310() {
        assertCompiles("RegexTest_310.xsd");
    }

    /**
     * TEST :branch : RegexTest_311
     */
    @Test
    @Tag("positive")
    public void RegexTest_311() {
        assertCompiles("RegexTest_311.xsd");
    }

    /**
     * TEST :branch : RegexTest_312
     */
    @Test
    @Tag("positive")
    public void RegexTest_312() {
        assertCompiles("RegexTest_312.xsd");
    }

    /**
     * TEST :branch : RegexTest_313
     */
    @Test
    @Tag("positive")
    public void RegexTest_313() {
        assertCompiles("RegexTest_313.xsd");
    }

    /**
     * TEST :branch : RegexTest_314
     */
    @Test
    @Tag("positive")
    public void RegexTest_314() {
        assertCompiles("RegexTest_314.xsd");
    }

    /**
     * TEST :branch : RegexTest_315
     */
    @Test
    @Tag("positive")
    public void RegexTest_315() {
        assertCompiles("RegexTest_315.xsd");
    }

    /**
     * Legacy test case: RegexTest_315.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_315_document() throws Exception {
        validDocument("RegexTest_315.xsd", "RegexTest_315.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_315_validationCheck() throws Exception {
        validationCheck("RegexTest_315.xsd", "RegexTest_315.xml");
    }

    /**
     * TEST :branch : RegexTest_316
     */
    @Test
    @Tag("positive")
    public void RegexTest_316() {
        assertCompiles("RegexTest_316.xsd");
    }

    /**
     * Legacy test case: RegexTest_316.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_316_document() throws Exception {
        validDocument("RegexTest_316.xsd", "RegexTest_316.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_316_validationCheck() throws Exception {
        validationCheck("RegexTest_316.xsd", "RegexTest_316.xml");
    }

    /**
     * TEST :branch : RegexTest_317
     */
    @Test
    @Tag("positive")
    public void RegexTest_317() {
        assertCompiles("RegexTest_317.xsd");
    }

    /**
     * Legacy test case: RegexTest_317.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_317_document() throws Exception {
        validDocument("RegexTest_317.xsd", "RegexTest_317.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_317_validationCheck() throws Exception {
        validationCheck("RegexTest_317.xsd", "RegexTest_317.xml");
    }

    /**
     * TEST :branch : RegexTest_319
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_319() throws Exception {
        checkSignature("RegexTest_319.xsd");
    }

    /**
     * Legacy test case: RegexTest_319.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_319_document() throws Exception {
        validDocument("RegexTest_319.xsd", "RegexTest_319.xml", "regextest_319-RegexTest_319.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_319_validationCheck() throws Exception {
        validationCheck("RegexTest_319.xsd", "RegexTest_319.xml");
    }

    /**
     * TEST :branch : RegexTest_322
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_322() throws Exception {
        checkSignature("RegexTest_322.xsd");
    }

    /**
     * TEST :branch : RegexTest_323
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_323() throws Exception {
        checkSignature("RegexTest_323.xsd");
    }

    /**
     * TEST :branch : RegexTest_324
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_324() throws Exception {
        checkSignature("RegexTest_324.xsd");
    }

    /**
     * TEST :branch : RegexTest_325
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_325() throws Exception {
        checkSignature("RegexTest_325.xsd");
    }

    /**
     * TEST :branch : RegexTest_326
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_326() throws Exception {
        checkSignature("RegexTest_326.xsd");
    }

    /**
     * TEST :branch : RegexTest_327
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_327() throws Exception {
        checkSignature("RegexTest_327.xsd");
    }

    /**
     * TEST :branch : RegexTest_328
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_328() throws Exception {
        checkSignature("RegexTest_328.xsd");
    }

    /**
     * TEST :branch : RegexTest_329
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_329() throws Exception {
        checkSignature("RegexTest_329.xsd");
    }

    /**
     * TEST :branch : RegexTest_33
     */
    @Test
    @Tag("positive")
    public void RegexTest_33() {
        assertCompiles("RegexTest_33.xsd");
    }

    /**
     * TEST :branch : RegexTest_332
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_332() throws Exception {
        checkSignature("RegexTest_332.xsd");
    }

    /**
     * TEST :branch : RegexTest_333
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_333() throws Exception {
        checkSignature("RegexTest_333.xsd");
    }

    /**
     * TEST :branch : RegexTest_334
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_334() throws Exception {
        checkSignature("RegexTest_334.xsd");
    }

    /**
     * TEST :branch : RegexTest_335
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_335() throws Exception {
        checkSignature("RegexTest_335.xsd");
    }

    /**
     * TEST :branch : RegexTest_336
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_336() throws Exception {
        checkSignature("RegexTest_336.xsd");
    }

    /**
     * TEST :branch : RegexTest_337
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_337() throws Exception {
        checkSignature("RegexTest_337.xsd");
    }

    /**
     * TEST :branch : RegexTest_339
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_339() throws Exception {
        checkSignature("RegexTest_339.xsd");
    }

    /**
     * TEST :branch : RegexTest_34
     */
    @Test
    @Tag("positive")
    public void RegexTest_34() {
        assertCompiles("RegexTest_34.xsd");
    }

    /**
     * Legacy test case: RegexTest_34.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_34_document() throws Exception {
        validDocument("RegexTest_34.xsd", "RegexTest_34.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_34_validationCheck() throws Exception {
        validationCheck("RegexTest_34.xsd", "RegexTest_34.xml");
    }

    /**
     * TEST :branch : RegexTest_340
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_340() throws Exception {
        checkSignature("RegexTest_340.xsd");
    }

    /**
     * TEST :branch : RegexTest_341
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_341() throws Exception {
        checkSignature("RegexTest_341.xsd");
    }

    /**
     * TEST :branch : RegexTest_342
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_342() throws Exception {
        checkSignature("RegexTest_342.xsd");
    }

    /**
     * TEST :branch : RegexTest_343
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_343() throws Exception {
        checkSignature("RegexTest_343.xsd");
    }

    /**
     * TEST :branch : RegexTest_344
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_344() throws Exception {
        checkSignature("RegexTest_344.xsd");
    }

    /**
     * TEST :branch : RegexTest_345
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_345() throws Exception {
        checkSignature("RegexTest_345.xsd");
    }

    /**
     * TEST :branch : RegexTest_346
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_346() throws Exception {
        checkSignature("RegexTest_346.xsd");
    }

    /**
     * TEST :branch : RegexTest_347
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_347() throws Exception {
        checkSignature("RegexTest_347.xsd");
    }

    /**
     * TEST :branch : RegexTest_348
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_348() throws Exception {
        checkSignature("RegexTest_348.xsd");
    }

    /**
     * TEST :branch : RegexTest_349
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_349() throws Exception {
        checkSignature("RegexTest_349.xsd");
    }

    /**
     * TEST :branch : RegexTest_35
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_35() throws Exception {
        checkSignature("RegexTest_35.xsd");
    }

    /**
     * TEST :branch : RegexTest_350
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_350() throws Exception {
        checkSignature("RegexTest_350.xsd");
    }

    /**
     * TEST :branch : RegexTest_352
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_352() throws Exception {
        checkSignature("RegexTest_352.xsd");
    }

    /**
     * TEST :branch : RegexTest_353
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_353() throws Exception {
        checkSignature("RegexTest_353.xsd");
    }

    /**
     * TEST :branch : RegexTest_354
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_354() throws Exception {
        checkSignature("RegexTest_354.xsd");
    }

    /**
     * TEST :branch : RegexTest_356
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_356() throws Exception {
        checkSignature("RegexTest_356.xsd");
    }

    /**
     * TEST :branch : RegexTest_357
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_357() throws Exception {
        checkSignature("RegexTest_357.xsd");
    }

    /**
     * TEST :branch : RegexTest_358
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_358() throws Exception {
        checkSignature("RegexTest_358.xsd");
    }

    /**
     * TEST :branch : RegexTest_359
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_359() throws Exception {
        checkSignature("RegexTest_359.xsd");
    }

    /**
     * TEST :branch : RegexTest_36
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_36() throws Exception {
        checkSignature("RegexTest_36.xsd");
    }

    /**
     * TEST :branch : RegexTest_363
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_363() throws Exception {
        checkSignature("RegexTest_363.xsd");
    }

    /**
     * TEST :branch : RegexTest_364
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_364() throws Exception {
        checkSignature("RegexTest_364.xsd");
    }

    /**
     * TEST :branch : RegexTest_365
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_365() throws Exception {
        checkSignature("RegexTest_365.xsd");
    }

    /**
     * TEST :branch : RegexTest_367
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_367() throws Exception {
        checkSignature("RegexTest_367.xsd");
    }

    /**
     * TEST :branch : RegexTest_37
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_37() throws Exception {
        checkSignature("RegexTest_37.xsd");
    }

    /**
     * TEST :branch : RegexTest_370
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_370() throws Exception {
        checkSignature("RegexTest_370.xsd");
    }

    /**
     * TEST :branch : RegexTest_371
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_371() throws Exception {
        checkSignature("RegexTest_371.xsd");
    }

    /**
     * TEST :branch : RegexTest_372
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_372() throws Exception {
        checkSignature("RegexTest_372.xsd");
    }

    /**
     * TEST :branch : RegexTest_373
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_373() throws Exception {
        checkSignature("RegexTest_373.xsd");
    }

    /**
     * TEST :branch : RegexTest_374
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_374() throws Exception {
        checkSignature("RegexTest_374.xsd");
    }

    /**
     * TEST :branch : RegexTest_375
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_375() throws Exception {
        checkSignature("RegexTest_375.xsd");
    }

    /**
     * TEST :branch : RegexTest_38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_38() throws Exception {
        checkSignature("RegexTest_38.xsd");
    }

    /**
     * TEST :branch : RegexTest_39
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_39() throws Exception {
        checkSignature("RegexTest_39.xsd");
    }

    /**
     * TEST :branch : RegexTest_4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_4() throws Exception {
        checkSignature("RegexTest_4.xsd");
    }

    /**
     * Legacy test case: RegexTest_4.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_4_document() throws Exception {
        validDocument("RegexTest_4.xsd", "RegexTest_4.xml", "regextest_4-RegexTest_4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_4_validationCheck() throws Exception {
        validationCheck("RegexTest_4.xsd", "RegexTest_4.xml");
    }

    /**
     * TEST :branch : RegexTest_40
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_40() throws Exception {
        checkSignature("RegexTest_40.xsd");
    }

    /**
     * TEST :branch : RegexTest_41
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_41() throws Exception {
        checkSignature("RegexTest_41.xsd");
    }

    /**
     * Legacy test case: RegexTest_41.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_41_document() throws Exception {
        validDocument("RegexTest_41.xsd", "RegexTest_41.xml", "regextest_41-RegexTest_41.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_41_validationCheck() throws Exception {
        validationCheck("RegexTest_41.xsd", "RegexTest_41.xml");
    }

    /**
     * TEST :branch : RegexTest_42
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_42() throws Exception {
        checkSignature("RegexTest_42.xsd");
    }

    /**
     * Legacy test case: RegexTest_42.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_42_document() throws Exception {
        validDocument("RegexTest_42.xsd", "RegexTest_42.xml", "regextest_42-RegexTest_42.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_42_validationCheck() throws Exception {
        validationCheck("RegexTest_42.xsd", "RegexTest_42.xml");
    }

    /**
     * TEST :branch : RegexTest_420
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_420() throws Exception {
        checkSignature("RegexTest_420.xsd");
    }

    /**
     * TEST :branch : RegexTest_421
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_421() throws Exception {
        checkSignature("RegexTest_421.xsd");
    }

    /**
     * TEST :branch : RegexTest_422
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_422() throws Exception {
        checkSignature("RegexTest_422.xsd");
    }

    /**
     * TEST :branch : RegexTest_424
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_424() throws Exception {
        checkSignature("RegexTest_424.xsd");
    }

    /**
     * TEST :branch : RegexTest_425
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_425() throws Exception {
        checkSignature("RegexTest_425.xsd");
    }

    /**
     * TEST :branch : RegexTest_426
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_426() throws Exception {
        checkSignature("RegexTest_426.xsd");
    }

    /**
     * TEST :branch : RegexTest_429
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_429() throws Exception {
        checkSignature("RegexTest_429.xsd");
    }

    /**
     * TEST :branch : RegexTest_43
     */
    @Test
    @Tag("positive")
    public void RegexTest_43() {
        assertCompiles("RegexTest_43.xsd");
    }
}
