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
public class RegexTest_1Test extends MultiSchemaTestSupport {

    public RegexTest_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1() throws Exception {
        checkSignature("RegexTest_1.xsd");
    }

    /**
     * Legacy test case: RegexTest_1.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_1_document() throws Exception {
        validDocument("RegexTest_1.xsd", "RegexTest_1.xml", "regextest_1-RegexTest_1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_1_validationCheck() throws Exception {
        validationCheck("RegexTest_1.xsd", "RegexTest_1.xml");
    }

    /**
     * TEST :branch : RegexTest_10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_10() throws Exception {
        checkSignature("RegexTest_10.xsd");
    }

    /**
     * TEST :branch : RegexTest_1000
     */
    @Test
    @Tag("positive")
    public void RegexTest_1000() {
        assertCompiles("RegexTest_1000.xsd");
    }

    /**
     * TEST :branch : RegexTest_1001
     */
    @Test
    @Tag("positive")
    public void RegexTest_1001() {
        assertCompiles("RegexTest_1001.xsd");
    }

    /**
     * TEST :branch : RegexTest_1002
     */
    @Test
    @Tag("positive")
    public void RegexTest_1002() {
        assertCompiles("RegexTest_1002.xsd");
    }

    /**
     * TEST :branch : RegexTest_1003
     */
    @Test
    @Tag("positive")
    public void RegexTest_1003() {
        assertCompiles("RegexTest_1003.xsd");
    }

    /**
     * TEST :branch : RegexTest_1004
     */
    @Test
    @Tag("positive")
    public void RegexTest_1004() {
        assertCompiles("RegexTest_1004.xsd");
    }

    /**
     * TEST :branch : RegexTest_1005
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1005() throws Exception {
        checkSignature("RegexTest_1005.xsd");
    }

    /**
     * TEST :branch : RegexTest_1006
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1006() throws Exception {
        checkSignature("RegexTest_1006.xsd");
    }

    /**
     * TEST :branch : RegexTest_1007
     */
    @Test
    @Tag("positive")
    public void RegexTest_1007() {
        assertCompiles("RegexTest_1007.xsd");
    }

    /**
     * TEST :branch : RegexTest_1008
     */
    @Test
    @Tag("positive")
    public void RegexTest_1008() {
        assertCompiles("RegexTest_1008.xsd");
    }

    /**
     * TEST :branch : RegexTest_1009
     */
    @Test
    @Tag("positive")
    public void RegexTest_1009() {
        assertCompiles("RegexTest_1009.xsd");
    }

    /**
     * TEST :branch : RegexTest_1010
     */
    @Test
    @Tag("positive")
    public void RegexTest_1010() {
        assertCompiles("RegexTest_1010.xsd");
    }

    /**
     * TEST :branch : RegexTest_1011
     */
    @Test
    @Tag("positive")
    public void RegexTest_1011() {
        assertCompiles("RegexTest_1011.xsd");
    }

    /**
     * TEST :branch : RegexTest_1012
     */
    @Test
    @Tag("positive")
    public void RegexTest_1012() {
        assertCompiles("RegexTest_1012.xsd");
    }

    /**
     * TEST :branch : RegexTest_1013
     */
    @Test
    @Tag("positive")
    public void RegexTest_1013() {
        assertCompiles("RegexTest_1013.xsd");
    }

    /**
     * TEST :branch : RegexTest_1014
     */
    @Test
    @Tag("positive")
    public void RegexTest_1014() {
        assertCompiles("RegexTest_1014.xsd");
    }

    /**
     * TEST :branch : RegexTest_1015
     */
    @Test
    @Tag("positive")
    public void RegexTest_1015() {
        assertCompiles("RegexTest_1015.xsd");
    }

    /**
     * TEST :branch : RegexTest_1016
     */
    @Test
    @Tag("positive")
    public void RegexTest_1016() {
        assertCompiles("RegexTest_1016.xsd");
    }

    /**
     * TEST :branch : RegexTest_1017
     */
    @Test
    @Tag("positive")
    public void RegexTest_1017() {
        assertCompiles("RegexTest_1017.xsd");
    }

    /**
     * TEST :branch : RegexTest_1018
     */
    @Test
    @Tag("positive")
    public void RegexTest_1018() {
        assertCompiles("RegexTest_1018.xsd");
    }

    /**
     * TEST :branch : RegexTest_1019
     */
    @Test
    @Tag("positive")
    public void RegexTest_1019() {
        assertCompiles("RegexTest_1019.xsd");
    }

    /**
     * TEST :branch : RegexTest_1020
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1020() throws Exception {
        checkSignature("RegexTest_1020.xsd");
    }

    /**
     * TEST :branch : RegexTest_1021
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1021() throws Exception {
        checkSignature("RegexTest_1021.xsd");
    }

    /**
     * TEST :branch : RegexTest_1022
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1022() throws Exception {
        checkSignature("RegexTest_1022.xsd");
    }

    /**
     * TEST :branch : RegexTest_1023
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1023() throws Exception {
        checkSignature("RegexTest_1023.xsd");
    }

    /**
     * TEST :branch : RegexTest_1024
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1024() throws Exception {
        checkSignature("RegexTest_1024.xsd");
    }

    /**
     * TEST :branch : RegexTest_1025
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1025() throws Exception {
        checkSignature("RegexTest_1025.xsd");
    }

    /**
     * TEST :branch : RegexTest_1026
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1026() throws Exception {
        checkSignature("RegexTest_1026.xsd");
    }

    /**
     * TEST :branch : RegexTest_1027
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1027() throws Exception {
        checkSignature("RegexTest_1027.xsd");
    }

    /**
     * TEST :branch : RegexTest_1028
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1028() throws Exception {
        checkSignature("RegexTest_1028.xsd");
    }

    /**
     * TEST :branch : RegexTest_1029
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1029() throws Exception {
        checkSignature("RegexTest_1029.xsd");
    }

    /**
     * TEST :branch : RegexTest_1030
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1030() throws Exception {
        checkSignature("RegexTest_1030.xsd");
    }

    /**
     * TEST :branch : RegexTest_1031
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1031() throws Exception {
        checkSignature("RegexTest_1031.xsd");
    }

    /**
     * TEST :branch : RegexTest_1032
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1032() throws Exception {
        checkSignature("RegexTest_1032.xsd");
    }

    /**
     * TEST :branch : RegexTest_1033
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1033() throws Exception {
        checkSignature("RegexTest_1033.xsd");
    }

    /**
     * TEST :branch : RegexTest_1034
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1034() throws Exception {
        checkSignature("RegexTest_1034.xsd");
    }

    /**
     * TEST :branch : RegexTest_1035
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1035() throws Exception {
        checkSignature("RegexTest_1035.xsd");
    }

    /**
     * TEST :branch : RegexTest_1036
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1036() throws Exception {
        checkSignature("RegexTest_1036.xsd");
    }

    /**
     * TEST :branch : RegexTest_1037
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1037() throws Exception {
        checkSignature("RegexTest_1037.xsd");
    }

    /**
     * TEST :branch : RegexTest_1038
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1038() throws Exception {
        checkSignature("RegexTest_1038.xsd");
    }

    /**
     * TEST :branch : RegexTest_1039
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1039() throws Exception {
        checkSignature("RegexTest_1039.xsd");
    }

    /**
     * TEST :branch : RegexTest_1040
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1040() throws Exception {
        checkSignature("RegexTest_1040.xsd");
    }

    /**
     * TEST :branch : RegexTest_1041
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1041() throws Exception {
        checkSignature("RegexTest_1041.xsd");
    }

    /**
     * TEST :branch : RegexTest_1042
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1042() throws Exception {
        checkSignature("RegexTest_1042.xsd");
    }

    /**
     * TEST :branch : RegexTest_1043
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1043() throws Exception {
        checkSignature("RegexTest_1043.xsd");
    }

    /**
     * TEST :branch : RegexTest_1044
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1044() throws Exception {
        checkSignature("RegexTest_1044.xsd");
    }

    /**
     * TEST :branch : RegexTest_1045
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1045() throws Exception {
        checkSignature("RegexTest_1045.xsd");
    }

    /**
     * TEST :branch : RegexTest_1046
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1046() throws Exception {
        checkSignature("RegexTest_1046.xsd");
    }

    /**
     * TEST :branch : RegexTest_1047
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1047() throws Exception {
        checkSignature("RegexTest_1047.xsd");
    }

    /**
     * TEST :branch : RegexTest_1048
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1048() throws Exception {
        checkSignature("RegexTest_1048.xsd");
    }

    /**
     * TEST :branch : RegexTest_1049
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1049() throws Exception {
        checkSignature("RegexTest_1049.xsd");
    }

    /**
     * TEST :branch : RegexTest_1050
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1050() throws Exception {
        checkSignature("RegexTest_1050.xsd");
    }

    /**
     * TEST :branch : RegexTest_1051
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1051() throws Exception {
        checkSignature("RegexTest_1051.xsd");
    }

    /**
     * TEST :branch : RegexTest_1052
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1052() throws Exception {
        checkSignature("RegexTest_1052.xsd");
    }

    /**
     * TEST :branch : RegexTest_1053
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1053() throws Exception {
        checkSignature("RegexTest_1053.xsd");
    }

    /**
     * TEST :branch : RegexTest_1054
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1054() throws Exception {
        checkSignature("RegexTest_1054.xsd");
    }

    /**
     * TEST :branch : RegexTest_1055
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1055() throws Exception {
        checkSignature("RegexTest_1055.xsd");
    }

    /**
     * TEST :branch : RegexTest_1056
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1056() throws Exception {
        checkSignature("RegexTest_1056.xsd");
    }

    /**
     * TEST :branch : RegexTest_1057
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1057() throws Exception {
        checkSignature("RegexTest_1057.xsd");
    }

    /**
     * TEST :branch : RegexTest_1058
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1058() throws Exception {
        checkSignature("RegexTest_1058.xsd");
    }

    /**
     * TEST :branch : RegexTest_1059
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1059() throws Exception {
        checkSignature("RegexTest_1059.xsd");
    }

    /**
     * TEST :branch : RegexTest_1060
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1060() throws Exception {
        checkSignature("RegexTest_1060.xsd");
    }

    /**
     * TEST :branch : RegexTest_1061
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1061() throws Exception {
        checkSignature("RegexTest_1061.xsd");
    }

    /**
     * TEST :branch : RegexTest_1062
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1062() throws Exception {
        checkSignature("RegexTest_1062.xsd");
    }

    /**
     * TEST :branch : RegexTest_1063
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1063() throws Exception {
        checkSignature("RegexTest_1063.xsd");
    }

    /**
     * TEST :branch : RegexTest_1064
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1064() throws Exception {
        checkSignature("RegexTest_1064.xsd");
    }

    /**
     * TEST :branch : RegexTest_1065
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1065() throws Exception {
        checkSignature("RegexTest_1065.xsd");
    }

    /**
     * TEST :branch : RegexTest_1066
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1066() throws Exception {
        checkSignature("RegexTest_1066.xsd");
    }

    /**
     * TEST :branch : RegexTest_1067
     */
    @Test
    @Tag("negative")
    public void RegexTest_1067() {
        assertCompilationFails("RegexTest_1067.xsd");
    }

    /**
     * TEST :branch : RegexTest_1068
     */
    @Test
    @Tag("negative")
    public void RegexTest_1068() {
        assertCompilationFails("RegexTest_1068.xsd");
    }

    /**
     * TEST :branch : RegexTest_1069
     */
    @Test
    @Tag("negative")
    public void RegexTest_1069() {
        assertCompilationFails("RegexTest_1069.xsd");
    }

    /**
     * TEST :branch : RegexTest_1070
     */
    @Test
    @Tag("positive")
    public void RegexTest_1070() {
        assertCompiles("RegexTest_1070.xsd");
    }

    /**
     * TEST :branch : RegexTest_1071
     */
    @Test
    @Tag("positive")
    public void RegexTest_1071() {
        assertCompiles("RegexTest_1071.xsd");
    }

    /**
     * TEST :branch : RegexTest_1072
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1072() throws Exception {
        checkSignature("RegexTest_1072.xsd");
    }

    /**
     * TEST :branch : RegexTest_1073
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1073() throws Exception {
        checkSignature("RegexTest_1073.xsd");
    }

    /**
     * TEST :branch : RegexTest_1074
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1074() throws Exception {
        checkSignature("RegexTest_1074.xsd");
    }

    /**
     * TEST :branch : RegexTest_1075
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1075() throws Exception {
        checkSignature("RegexTest_1075.xsd");
    }

    /**
     * TEST :branch : RegexTest_1076
     */
    @Test
    @Tag("positive")
    public void RegexTest_1076() {
        assertCompiles("RegexTest_1076.xsd");
    }

    /**
     * TEST :branch : RegexTest_1077
     */
    @Test
    @Tag("positive")
    public void RegexTest_1077() {
        assertCompiles("RegexTest_1077.xsd");
    }

    /**
     * TEST :branch : RegexTest_1078
     */
    @Test
    @Tag("positive")
    public void RegexTest_1078() {
        assertCompiles("RegexTest_1078.xsd");
    }

    /**
     * TEST :branch : RegexTest_1079
     */
    @Test
    @Tag("positive")
    public void RegexTest_1079() {
        assertCompiles("RegexTest_1079.xsd");
    }

    /**
     * TEST :branch : RegexTest_1080
     */
    @Test
    @Tag("positive")
    public void RegexTest_1080() {
        assertCompiles("RegexTest_1080.xsd");
    }

    /**
     * TEST :branch : RegexTest_1081
     */
    @Test
    @Tag("positive")
    public void RegexTest_1081() {
        assertCompiles("RegexTest_1081.xsd");
    }

    /**
     * TEST :branch : RegexTest_1082
     */
    @Test
    @Tag("positive")
    public void RegexTest_1082() {
        assertCompiles("RegexTest_1082.xsd");
    }

    /**
     * TEST :branch : RegexTest_1083
     */
    @Test
    @Tag("positive")
    public void RegexTest_1083() {
        assertCompiles("RegexTest_1083.xsd");
    }

    /**
     * TEST :branch : RegexTest_1084
     */
    @Test
    @Tag("positive")
    public void RegexTest_1084() {
        assertCompiles("RegexTest_1084.xsd");
    }

    /**
     * TEST :branch : RegexTest_1085
     */
    @Test
    @Tag("positive")
    public void RegexTest_1085() {
        assertCompiles("RegexTest_1085.xsd");
    }

    /**
     * TEST :branch : RegexTest_1086
     */
    @Test
    @Tag("positive")
    public void RegexTest_1086() {
        assertCompiles("RegexTest_1086.xsd");
    }

    /**
     * TEST :branch : RegexTest_1087
     */
    @Test
    @Tag("positive")
    public void RegexTest_1087() {
        assertCompiles("RegexTest_1087.xsd");
    }

    /**
     * TEST :branch : RegexTest_1088
     */
    @Test
    @Tag("positive")
    public void RegexTest_1088() {
        assertCompiles("RegexTest_1088.xsd");
    }

    /**
     * TEST :branch : RegexTest_1089
     */
    @Test
    @Tag("positive")
    public void RegexTest_1089() {
        assertCompiles("RegexTest_1089.xsd");
    }

    /**
     * TEST :branch : RegexTest_1090
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1090() throws Exception {
        checkSignature("RegexTest_1090.xsd");
    }

    /**
     * TEST :branch : RegexTest_1091
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1091() throws Exception {
        checkSignature("RegexTest_1091.xsd");
    }

    /**
     * TEST :branch : RegexTest_1092
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1092() throws Exception {
        checkSignature("RegexTest_1092.xsd");
    }

    /**
     * TEST :branch : RegexTest_1093
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1093() throws Exception {
        checkSignature("RegexTest_1093.xsd");
    }

    /**
     * TEST :branch : RegexTest_1094
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1094() throws Exception {
        checkSignature("RegexTest_1094.xsd");
    }

    /**
     * TEST :branch : RegexTest_1095
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1095() throws Exception {
        checkSignature("RegexTest_1095.xsd");
    }

    /**
     * TEST :branch : RegexTest_1096
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1096() throws Exception {
        checkSignature("RegexTest_1096.xsd");
    }
}
