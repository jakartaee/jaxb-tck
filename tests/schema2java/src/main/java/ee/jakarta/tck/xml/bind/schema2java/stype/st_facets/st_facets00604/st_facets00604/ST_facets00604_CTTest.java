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

package ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00604.st_facets00604;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Enumeration values contain lower case and upper case letters and non-letter characters. (content tree test)
 *
 * Declare a simple type based on NCName and restricted with several enumeration
 *         values that contain lower case and upper case letters and non-letter characters:
 *         "aaaa",  "bbbB",  "ccCc",  "ddDD",  "eEee",
 *         "fFfF",  "pPPp",  "gGGG",  "Hhhh",  "IiiI",  "JjJj",
 *         "KkKK",  "LLll",  "MMmM",  "NNNn",  "OOOO",
 *         "bbb0",  "cc0c",  "dd00",  "e0ee",  "f0f0",  "p00p",  "g000",
 *         "bbb_",  "cc_c",  "dd__",  "e_ee",  "f_f_",  "p__p",  "g___",
 *         "H111",  "I11I",  "J1J1",  "K1KK",  "LL11",  "MM1M",  "NNN1",
 *         "H---",  "I--I",  "J-J-",  "K-KK",  "LL--",  "MM-M",  "NNN-".
 *
 *         The document uses each of the values.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/structures/SType/ST_facets/ST_facets00604/ST_facets00604_CTTests.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group. The EnumConstant cases tested JAXB 1.0 typesafe-enum constants and were dropped.
 */
@Tag("positive")
public class ST_facets00604_CTTest extends GeneratedCodeTestSupport {

    public ST_facets00604_CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00604.st_facets00604", "ST_facets00604.xsd", "ST_facets00604.xsd");
    }

    /**
     * General check of the get method.
     *
     * The test unmarshals ST_facets00604_p.xml and expects the returned object
     * to contain a list with all enumeration values.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        S [] enumConst = {
            S.AAAA, S.BBB_B, S.CC_CC, S.DD_DD, S.E_EEE, S.F_FF_F, S.P_P_PP, 
            S.G_GGG, S.HHHH, S.III_I, S.JJ_JJ, S.KK_KK, S.L_LLL, S.M_MM_M, 
            S.NN_NN, S.OOOO, S.BBB_0, S.CC_0_C, S.DD_00, S.E_0_EE, S.F_0_F_0, 
            S.P_00_P, S.G_000, S.BBB, S.CC_C, S.DD, S.E_EE, S.F_F, S.P_P, 
            S.G, S.H_111, S.I_11_I, S.J_1_J_1, S.K_1_KK, S.LL_11, S.MM_1_M, 
            S.NNN_1, S.H, S.I_I, S.J_J, S.K_KK, S.LL, S.MM_M, S.NNN
        };
        Root root = (Root)unmarshal("ST_facets00604_p.xml");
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
     * Validation check of ST_facets00604_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_ST_facets00604_p() throws Exception {
        validationCheck("ST_facets00604_p.xml");
    }
}
