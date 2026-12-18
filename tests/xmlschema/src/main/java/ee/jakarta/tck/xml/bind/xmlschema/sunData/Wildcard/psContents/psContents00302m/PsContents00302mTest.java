/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.Wildcard.psContents.psContents00302m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/Wildcard/psContents/psContents00302m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Wildcards">Wildcards</a>
 */
public class PsContents00302mTest extends MultiSchemaTestSupport {

    public PsContents00302mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcard.pscontents.pscontents00302m");
    }

    /**
     * processContents='lax' and the declaration is available (valid schema)
     *
     * <p>{process contents} controls the impact on *assessment* of the information items allowed by wildcards, as
     * follows: lax If the item, or any items among its [children] if it's an element information item, has a uniquely
     * determined declaration available, it must be *valid* with respect to that definition, that is, *validate* where you
     * can, don't worry when you can't.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void pscontents00302m1() throws Exception {
        checkSignature("psContents00302m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void pscontents00302m1_document() throws Exception {
        validDocument("psContents00302m1.xsd", "psContents00302m1_p.xml", "pscontents00302m1-psContents00302m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void pscontents00302m1_validationCheck() throws Exception {
        validationCheck("psContents00302m1.xsd", "psContents00302m1_p.xml");
    }

    /**
     * processContents='lax' and the declaration is not available (valid schema)
     *
     * <p>{process contents} controls the impact on *assessment* of the information items allowed by wildcards, as
     * follows: lax If the item, or any items among its [children] if it's an element information item, has a uniquely
     * determined declaration available, it must be *valid* with respect to that definition, that is, *validate* where you
     * can, don't worry when you can't.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void pscontents00302m2() throws Exception {
        checkSignature("psContents00302m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void pscontents00302m2_document() throws Exception {
        validDocument("psContents00302m2.xsd", "psContents00302m2_p.xml", "pscontents00302m2-psContents00302m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void pscontents00302m2_validationCheck() throws Exception {
        validationCheck("psContents00302m2.xsd", "psContents00302m2_p.xml");
    }
}
