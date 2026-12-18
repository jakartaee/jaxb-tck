/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00112.ad_name00112;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Attribute name contains 7 punctuation characters. (invalid schema)
 *
 * Declare an element with two attributes of type int. Name the first one
 *         using 7 punctuation characters:
 *         hyphen ('-', &#92;u002D, HYPHEN-MINUS), period ('.', &#92;u002E, FULL STOP),
 *         underscore ('_', &#92;u005F, LOW LINE),
 *         dot ('.', &#92;u00B7, MIDDLE DOT), &#92;u0387, GREEK ANO TELEIA,
 *         &#92;u06DD, ARABIC END OF AYAH and &#92;u06DE, ARABIC START OF RUB EL HIZB. Name the
 *         second attribute with the same name except the characters described.
 *
 *         Jakarta XML Binding maps the names to the same Java identifier so the binding compiler
 *         is expected to fail.
 *
 * <p>Migrated from {@code tests/schema2java/structures/AttrDecl/AD_name/AD_name00112/AD_name00112_n.test.xml}.
 */
@Tag("negative")
public class AD_name00112_nTest extends XjcTestSupport {

    public AD_name00112_nTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00112.ad_name00112", "AD_name00112.xsd");
    }

    /**
     * <p>Legacy test case: AD_name00112_n
     */
    @Test
    public void AD_name00112_n() {
        assertCompilationFails();
    }
}
