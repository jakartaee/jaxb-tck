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
public class ReHTest extends MultiSchemaTestSupport {

    public ReHTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='[\]', value='', type='error', RULE='21,22'
     */
    @Test
    @Tag("negative")
    public void reH1() {
        assertCompilationFails("reH1.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='[\\', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH10() throws Exception {
        checkSignature("reH10.xsd");
    }

    /**
     * Legacy test case: reH10.v
     */
    @Test
    @Tag("positive")
    public void reH10_document() throws Exception {
        validDocument("reH10.xsd", "reH10.xml", "reh10-reH10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH10_validationCheck() throws Exception {
        validationCheck("reH10.xsd", "reH10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='\]\', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH11() throws Exception {
        checkSignature("reH11.xsd");
    }

    /**
     * Legacy test case: reH11.v
     */
    @Test
    @Tag("positive")
    public void reH11_document() throws Exception {
        validDocument("reH11.xsd", "reH11.xml", "reh11-reH11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH11_validationCheck() throws Exception {
        validationCheck("reH11.xsd", "reH11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='[][', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH12() throws Exception {
        checkSignature("reH12.xsd");
    }

    /**
     * Legacy test case: reH12.v
     */
    @Test
    @Tag("positive")
    public void reH12_document() throws Exception {
        validDocument("reH12.xsd", "reH12.xml", "reh12-reH12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH12_validationCheck() throws Exception {
        validationCheck("reH12.xsd", "reH12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='\[][', type='invalid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH13() throws Exception {
        checkSignature("reH13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='\]\]', type='invalid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH14() throws Exception {
        checkSignature("reH14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='[][]', type='invalid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH15() throws Exception {
        checkSignature("reH15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[-]', value='-', type='valid', RULE='22'
     */
    @Test
    @Tag("positive")
    public void reH16() {
        assertCompiles("reH16.xsd");
    }

    /**
     * Legacy test case: reH16.v
     */
    @Test
    @Tag("positive")
    public void reH16_document() throws Exception {
        validDocument("reH16.xsd", "reH16.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH16_validationCheck() throws Exception {
        validationCheck("reH16.xsd", "reH16.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[-a]+', value='a--aa---', type='valid', RULE='22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH17() throws Exception {
        checkSignature("reH17.xsd");
    }

    /**
     * Legacy test case: reH17.v
     */
    @Test
    @Tag("positive")
    public void reH17_document() throws Exception {
        validDocument("reH17.xsd", "reH17.xml", "reh17-reH17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH17_validationCheck() throws Exception {
        validationCheck("reH17.xsd", "reH17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-]*', value='a--aa---', type='valid', RULE='22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH18() throws Exception {
        checkSignature("reH18.xsd");
    }

    /**
     * Legacy test case: reH18.v
     */
    @Test
    @Tag("positive")
    public void reH18_document() throws Exception {
        validDocument("reH18.xsd", "reH18.xml", "reh18-reH18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH18_validationCheck() throws Exception {
        validationCheck("reH18.xsd", "reH18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-a-x-x]+', value='a-x', type='valid', RULE='22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH19() throws Exception {
        checkSignature("reH19.xsd");
    }

    /**
     * Legacy test case: reH19.v
     */
    @Test
    @Tag("positive")
    public void reH19_document() throws Exception {
        validDocument("reH19.xsd", "reH19.xml", "reh19-reH19.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH19_validationCheck() throws Exception {
        validationCheck("reH19.xsd", "reH19.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-a-x-x]+', value='j', type='invalid', RULE='22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH20() throws Exception {
        checkSignature("reH20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-a-x-x]+', value='a-b', type='invalid', RULE='22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH21() throws Exception {
        checkSignature("reH21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='\', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH4() throws Exception {
        checkSignature("reH4.xsd");
    }

    /**
     * Legacy test case: reH4.v
     */
    @Test
    @Tag("positive")
    public void reH4_document() throws Exception {
        validDocument("reH4.xsd", "reH4.xml", "reh4-reH4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH4_validationCheck() throws Exception {
        validationCheck("reH4.xsd", "reH4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='[', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH5() throws Exception {
        checkSignature("reH5.xsd");
    }

    /**
     * Legacy test case: reH5.v
     */
    @Test
    @Tag("positive")
    public void reH5_document() throws Exception {
        validDocument("reH5.xsd", "reH5.xml", "reh5-reH5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH5_validationCheck() throws Exception {
        validationCheck("reH5.xsd", "reH5.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value=']', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH6() throws Exception {
        checkSignature("reH6.xsd");
    }

    /**
     * Legacy test case: reH6.v
     */
    @Test
    @Tag("positive")
    public void reH6_document() throws Exception {
        validDocument("reH6.xsd", "reH6.xml", "reh6-reH6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH6_validationCheck() throws Exception {
        validationCheck("reH6.xsd", "reH6.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='\[', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH7() throws Exception {
        checkSignature("reH7.xsd");
    }

    /**
     * Legacy test case: reH7.v
     */
    @Test
    @Tag("positive")
    public void reH7_document() throws Exception {
        validDocument("reH7.xsd", "reH7.xml", "reh7-reH7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH7_validationCheck() throws Exception {
        validationCheck("reH7.xsd", "reH7.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='\[]', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH8() throws Exception {
        checkSignature("reH8.xsd");
    }

    /**
     * Legacy test case: reH8.v
     */
    @Test
    @Tag("positive")
    public void reH8_document() throws Exception {
        validDocument("reH8.xsd", "reH8.xml", "reh8-reH8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH8_validationCheck() throws Exception {
        validationCheck("reH8.xsd", "reH8.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\[\]]{0,3}', value='[]', type='valid', RULE='21,22'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reH9() throws Exception {
        checkSignature("reH9.xsd");
    }

    /**
     * Legacy test case: reH9.v
     */
    @Test
    @Tag("positive")
    public void reH9_document() throws Exception {
        validDocument("reH9.xsd", "reH9.xml", "reh9-reH9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reH9_validationCheck() throws Exception {
        validationCheck("reH9.xsd", "reH9.xml");
    }
}
