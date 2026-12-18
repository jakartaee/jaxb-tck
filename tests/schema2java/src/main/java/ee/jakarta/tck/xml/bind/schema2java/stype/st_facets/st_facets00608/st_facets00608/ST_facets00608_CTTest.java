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

package ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00608.st_facets00608;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Enumeration values contain an uncased letter followed by upper or lower case letter. (content tree test)
 *
 * Declare a simple type based on NCName and restricted with enumeration
 *         values that contain one Unicode letter #x01BB which is neither upper nor lower.
 *
 *         The document ST_facets00608_p.xml sets all the attributes.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/structures/SType/ST_facets/ST_facets00608/ST_facets00608_CTTests.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group. The EnumConstant cases tested JAXB 1.0 typesafe-enum constants and were dropped.
 */
@Tag("positive")
public class ST_facets00608_CTTest extends GeneratedCodeTestSupport {

    public ST_facets00608_CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00608.st_facets00608", "ST_facets00608.xsd", "ST_facets00608.xsd");
    }

    /**
     * General check of the get method.
     *
     * The test unmarshals ST_facets00608_p.xml and expects the returned object
     * to contain a list with all enumeration values.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        S [] enumConst = {
            S.fromValue("A\u01bba"), S.fromValue("b\u01bbB")
        };
        Root root = (Root)unmarshal("ST_facets00608_p.xml");
        String failure = "";
        List list = root.getVal();

        if (list.size() != enumConst.length) {
            failure += "; list.size() == " + list.size() + ", expected " + enumConst.length;
        }

        for(int i = enumConst.length; --i >= 0;) {
            if (!list.contains(enumConst[i])) {
                failure += "; " + enumConst[i] + " is not found in the list";    
            } 
        }

        if (failure.length() == 0) {
            return;
        }

        throw new AssertionFailedError(failure.substring(2));
    }

    /**
     * Validation check of ST_facets00608_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_ST_facets00608_p() throws Exception {
        validationCheck("ST_facets00608_p.xml");
    }
}
