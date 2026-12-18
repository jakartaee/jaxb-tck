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

package ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00115.ad_name00115;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Attribute names contain only punctuation characters and digits. (valid schema)
 *
 * Declare an element with two attributes of type int. Name the first one
 *         as "_-." and the second one as "_-0.".
 *
 *         The document AD_name00115_p.xml sets the attributes to 0 and 1 respectively.
 *
 * <p>Migrated from {@code tests/schema2java/structures/AttrDecl/AD_name/AD_name00115/AD_name00115.test.xml}.
 */
@Tag("positive")
// On the exclude list (tests/TCK_Excludes.md): bug 7308669 (test_bug)
public class AD_name00115Test extends XjcTestSupport {

    public AD_name00115Test() {
        super("ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00115.ad_name00115", "AD_name00115.xsd", "AD_name00115.xsd");
    }

    /**
     * <p>Legacy test case: AD_name00115
     */
    @Test
    public void AD_name00115() throws Exception {
        checkSignature("AD_name00115.sig");
    }

    /**
     * General check of using attributes with only digits and punctuation characters in their names. (valid document)
     *
     * <p>Legacy test case: AD_name00115_p
     */
    @Test
    public void AD_name00115_p() throws Exception {
        validDocument("AD_name00115_p.xml", "ad_name00115-AD_name00115_p.jbx");
    }

    /**
     * Validation check of AD_name00115_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_name00115_p() throws Exception {
        validationCheck("AD_name00115_p.xml");
    }
}
