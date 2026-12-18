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

package ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00603.st_facets00603;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Enumeration values contain digits followed by a non-digit characters. (content tree test)
 *
 * Declare a simple type based on NCName and restricted with 3 enumeration
 *         values "aa111a2Aa", "aa22B3c" and "aa3-4_".
 *
 *         The document uses each of the values.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/structures/SType/ST_facets/ST_facets00603/ST_facets00603_CTTests.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group. The EnumConstant cases tested JAXB 1.0 typesafe-enum constants and were dropped.
 */
@Tag("positive")
public class ST_facets00603_CTTest extends GeneratedCodeTestSupport {

    public ST_facets00603_CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00603.st_facets00603", "ST_facets00603.xsd", "ST_facets00603.xsd");
    }

    /**
     * General check of the get method.
     *
     * The test unmarshals ST_facets00603_p.xml and expects the returned object
     * to contain a list with all enumeration values.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        S [] enumConst = {
            S.AA_111_A_2_AA, S.AA_22_B_3_C, S.AA_3_4
        };
        Root root = (Root)unmarshal("ST_facets00603_p.xml");
        String failure = "";
        List list = root.getVal();

        if (list.size() != 3) {
            failure += "; list.size() == " + list.size();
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
     * Validation check of ST_facets00603_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_ST_facets00603_p() throws Exception {
        validationCheck("ST_facets00603_p.xml");
    }
}
