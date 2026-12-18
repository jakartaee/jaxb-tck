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

package ee.jakarta.tck.xml.bind.schema_bind.bind_globalBindings.collectionType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Global customization of collectionType. (valid schema with
 * bindinfo)
 *
 * Test verifies generation of collection property as array.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_globalBindings/collectionType/collectionType00101m2.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class collectionType00101m2Test extends XjcTestSupport {

    public collectionType00101m2Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.collectiontype.collectiontype00101m2", "collectionType00101m2.xsd", "collectionType00101m2.xsd");
    }

    /**
     * <p>Legacy test case: collectionType00101m2
     */
    @Test
    public void collectionType00101m2() throws Exception {
        checkSignature("collectionType00101m2.sig");
    }

    /**
     * General check of binding schema components to java
     * representation. (valid document)
     *
     * <p>Legacy test case: collectionType00101m2_p
     */
    @Test
    public void collectionType00101m2_p() throws Exception {
        validDocument("collectionType00101m2.xml", "collectiontype00101m2-collectionType00101m2.jbx");
    }

    /**
     * Validation check of collectionType00101m2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_collectionType00101m2_p() throws Exception {
        validationCheck("collectionType00101m2.xml");
    }
}
