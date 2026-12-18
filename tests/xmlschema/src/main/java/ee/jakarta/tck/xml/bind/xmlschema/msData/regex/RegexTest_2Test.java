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
public class RegexTest_2Test extends MultiSchemaTestSupport {

    public RegexTest_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_1097
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1097() throws Exception {
        checkSignature("RegexTest_1097.xsd");
    }

    /**
     * TEST :branch : RegexTest_1098
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1098() throws Exception {
        checkSignature("RegexTest_1098.xsd");
    }

    /**
     * TEST :branch : RegexTest_1099
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1099() throws Exception {
        checkSignature("RegexTest_1099.xsd");
    }

    /**
     * TEST :branch : RegexTest_11
     */
    @Test
    @Tag("positive")
    public void RegexTest_11() {
        assertCompiles("RegexTest_11.xsd");
    }

    /**
     * TEST :branch : RegexTest_1100
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1100() throws Exception {
        checkSignature("RegexTest_1100.xsd");
    }

    /**
     * TEST :branch : RegexTest_1101
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1101() throws Exception {
        checkSignature("RegexTest_1101.xsd");
    }

    /**
     * TEST :branch : RegexTest_1102
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1102() throws Exception {
        checkSignature("RegexTest_1102.xsd");
    }

    /**
     * TEST :branch : RegexTest_1103
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1103() throws Exception {
        checkSignature("RegexTest_1103.xsd");
    }

    /**
     * TEST :branch : RegexTest_1104
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1104() throws Exception {
        checkSignature("RegexTest_1104.xsd");
    }

    /**
     * TEST :branch : RegexTest_1105
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1105() throws Exception {
        checkSignature("RegexTest_1105.xsd");
    }

    /**
     * TEST :branch : RegexTest_1106
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1106() throws Exception {
        checkSignature("RegexTest_1106.xsd");
    }

    /**
     * TEST :branch : RegexTest_1107
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1107() throws Exception {
        checkSignature("RegexTest_1107.xsd");
    }

    /**
     * TEST :branch : RegexTest_1108
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1108() throws Exception {
        checkSignature("RegexTest_1108.xsd");
    }

    /**
     * TEST :branch : RegexTest_1109
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1109() throws Exception {
        checkSignature("RegexTest_1109.xsd");
    }

    /**
     * TEST :branch : RegexTest_1110
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1110() throws Exception {
        checkSignature("RegexTest_1110.xsd");
    }

    /**
     * TEST :branch : RegexTest_1111
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1111() throws Exception {
        checkSignature("RegexTest_1111.xsd");
    }

    /**
     * TEST :branch : RegexTest_1112
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1112() throws Exception {
        checkSignature("RegexTest_1112.xsd");
    }

    /**
     * TEST :branch : RegexTest_1113
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1113() throws Exception {
        checkSignature("RegexTest_1113.xsd");
    }

    /**
     * TEST :branch : RegexTest_1114
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1114() throws Exception {
        checkSignature("RegexTest_1114.xsd");
    }

    /**
     * TEST :branch : RegexTest_1115
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1115() throws Exception {
        checkSignature("RegexTest_1115.xsd");
    }

    /**
     * TEST :branch : RegexTest_1116
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1116() throws Exception {
        checkSignature("RegexTest_1116.xsd");
    }

    /**
     * TEST :branch : RegexTest_1117
     */
    @Test
    @Tag("negative")
    public void RegexTest_1117() {
        assertCompilationFails("RegexTest_1117.xsd");
    }

    /**
     * TEST :branch : RegexTest_1118
     */
    @Test
    @Tag("negative")
    public void RegexTest_1118() {
        assertCompilationFails("RegexTest_1118.xsd");
    }

    /**
     * TEST :branch : RegexTest_1119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1119() throws Exception {
        checkSignature("RegexTest_1119.xsd");
    }

    /**
     * TEST :branch : RegexTest_1120
     */
    @Test
    @Tag("negative")
    public void RegexTest_1120() {
        assertCompilationFails("RegexTest_1120.xsd");
    }

    /**
     * TEST :branch : RegexTest_1121
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1121() throws Exception {
        checkSignature("RegexTest_1121.xsd");
    }

    /**
     * TEST :branch : RegexTest_1122
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1122() throws Exception {
        checkSignature("RegexTest_1122.xsd");
    }

    /**
     * TEST :branch : RegexTest_1123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1123() throws Exception {
        checkSignature("RegexTest_1123.xsd");
    }

    /**
     * TEST :branch : RegexTest_1124
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1124() throws Exception {
        checkSignature("RegexTest_1124.xsd");
    }

    /**
     * TEST :branch : RegexTest_1125
     */
    @Test
    @Tag("negative")
    public void RegexTest_1125() {
        assertCompilationFails("RegexTest_1125.xsd");
    }

    /**
     * TEST :branch : RegexTest_1126
     */
    @Test
    @Tag("negative")
    public void RegexTest_1126() {
        assertCompilationFails("RegexTest_1126.xsd");
    }

    /**
     * TEST :branch : RegexTest_1127
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1127() throws Exception {
        checkSignature("RegexTest_1127.xsd");
    }

    /**
     * TEST :branch : RegexTest_1128
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1128() throws Exception {
        checkSignature("RegexTest_1128.xsd");
    }

    /**
     * TEST :branch : RegexTest_1129
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1129() throws Exception {
        checkSignature("RegexTest_1129.xsd");
    }

    /**
     * TEST :branch : RegexTest_113
     */
    @Test
    @Tag("positive")
    public void RegexTest_113() {
        assertCompiles("RegexTest_113.xsd");
    }

    /**
     * TEST :branch : RegexTest_1130
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1130() throws Exception {
        checkSignature("RegexTest_1130.xsd");
    }

    /**
     * TEST :branch : RegexTest_1131
     */
    @Test
    @Tag("negative")
    public void RegexTest_1131() {
        assertCompilationFails("RegexTest_1131.xsd");
    }

    /**
     * TEST :branch : RegexTest_1132
     */
    @Test
    @Tag("positive")
    public void RegexTest_1132() {
        assertCompiles("RegexTest_1132.xsd");
    }

    /**
     * TEST :branch : RegexTest_1133
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1133() throws Exception {
        checkSignature("RegexTest_1133.xsd");
    }

    /**
     * TEST :branch : RegexTest_1134
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1134() throws Exception {
        checkSignature("RegexTest_1134.xsd");
    }

    /**
     * TEST :branch : RegexTest_1135
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1135() throws Exception {
        checkSignature("RegexTest_1135.xsd");
    }

    /**
     * TEST :branch : RegexTest_1136
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1136() throws Exception {
        checkSignature("RegexTest_1136.xsd");
    }

    /**
     * TEST :branch : RegexTest_1137
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1137() throws Exception {
        checkSignature("RegexTest_1137.xsd");
    }

    /**
     * TEST :branch : RegexTest_1138
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1138() throws Exception {
        checkSignature("RegexTest_1138.xsd");
    }

    /**
     * TEST :branch : RegexTest_1139
     */
    @Test
    @Tag("positive")
    public void RegexTest_1139() {
        assertCompiles("RegexTest_1139.xsd");
    }

    /**
     * TEST :branch : RegexTest_1140
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1140() throws Exception {
        checkSignature("RegexTest_1140.xsd");
    }

    /**
     * TEST :branch : RegexTest_1141
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1141() throws Exception {
        checkSignature("RegexTest_1141.xsd");
    }

    /**
     * TEST :branch : RegexTest_1142
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1142() throws Exception {
        checkSignature("RegexTest_1142.xsd");
    }

    /**
     * TEST :branch : RegexTest_1143
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1143() throws Exception {
        checkSignature("RegexTest_1143.xsd");
    }

    /**
     * TEST :branch : RegexTest_1144
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1144() throws Exception {
        checkSignature("RegexTest_1144.xsd");
    }

    /**
     * TEST :branch : RegexTest_1145
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1145() throws Exception {
        checkSignature("RegexTest_1145.xsd");
    }

    /**
     * TEST :branch : RegexTest_1146
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1146() throws Exception {
        checkSignature("RegexTest_1146.xsd");
    }

    /**
     * TEST :branch : RegexTest_1147
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1147() throws Exception {
        checkSignature("RegexTest_1147.xsd");
    }

    /**
     * TEST :branch : RegexTest_1148
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1148() throws Exception {
        checkSignature("RegexTest_1148.xsd");
    }

    /**
     * TEST :branch : RegexTest_1149
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1149() throws Exception {
        checkSignature("RegexTest_1149.xsd");
    }

    /**
     * TEST :branch : RegexTest_1150
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1150() throws Exception {
        checkSignature("RegexTest_1150.xsd");
    }

    /**
     * TEST :branch : RegexTest_1151
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1151() throws Exception {
        checkSignature("RegexTest_1151.xsd");
    }

    /**
     * TEST :branch : RegexTest_1152
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1152() throws Exception {
        checkSignature("RegexTest_1152.xsd");
    }

    /**
     * TEST :branch : RegexTest_1153
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1153() throws Exception {
        checkSignature("RegexTest_1153.xsd");
    }

    /**
     * TEST :branch : RegexTest_1154
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1154() throws Exception {
        checkSignature("RegexTest_1154.xsd");
    }

    /**
     * TEST :branch : RegexTest_1155
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1155() throws Exception {
        checkSignature("RegexTest_1155.xsd");
    }

    /**
     * TEST :branch : RegexTest_1156
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1156() throws Exception {
        checkSignature("RegexTest_1156.xsd");
    }

    /**
     * TEST :branch : RegexTest_1157
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1157() throws Exception {
        checkSignature("RegexTest_1157.xsd");
    }

    /**
     * TEST :branch : RegexTest_1158
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1158() throws Exception {
        checkSignature("RegexTest_1158.xsd");
    }

    /**
     * TEST :branch : RegexTest_1159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1159() throws Exception {
        checkSignature("RegexTest_1159.xsd");
    }

    /**
     * TEST :branch : RegexTest_116
     */
    @Test
    @Tag("positive")
    public void RegexTest_116() {
        assertCompiles("RegexTest_116.xsd");
    }

    /**
     * TEST :branch : RegexTest_1160
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1160() throws Exception {
        checkSignature("RegexTest_1160.xsd");
    }

    /**
     * TEST :branch : RegexTest_1161
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1161() throws Exception {
        checkSignature("RegexTest_1161.xsd");
    }

    /**
     * TEST :branch : RegexTest_1162
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1162() throws Exception {
        checkSignature("RegexTest_1162.xsd");
    }

    /**
     * TEST :branch : RegexTest_1163
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1163() throws Exception {
        checkSignature("RegexTest_1163.xsd");
    }

    /**
     * TEST :branch : RegexTest_1164
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1164() throws Exception {
        checkSignature("RegexTest_1164.xsd");
    }

    /**
     * TEST :branch : RegexTest_1165
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1165() throws Exception {
        checkSignature("RegexTest_1165.xsd");
    }

    /**
     * TEST :branch : RegexTest_1166
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1166() throws Exception {
        checkSignature("RegexTest_1166.xsd");
    }

    /**
     * TEST :branch : RegexTest_1167
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1167() throws Exception {
        checkSignature("RegexTest_1167.xsd");
    }

    /**
     * TEST :branch : RegexTest_1168
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1168() throws Exception {
        checkSignature("RegexTest_1168.xsd");
    }

    /**
     * TEST :branch : RegexTest_1169
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1169() throws Exception {
        checkSignature("RegexTest_1169.xsd");
    }

    /**
     * TEST :branch : RegexTest_117
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_117() throws Exception {
        checkSignature("RegexTest_117.xsd");
    }

    /**
     * TEST :branch : RegexTest_1170
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1170() throws Exception {
        checkSignature("RegexTest_1170.xsd");
    }

    /**
     * TEST :branch : RegexTest_1171
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1171() throws Exception {
        checkSignature("RegexTest_1171.xsd");
    }

    /**
     * TEST :branch : RegexTest_1172
     */
    @Test
    @Tag("positive")
    public void RegexTest_1172() {
        assertCompiles("RegexTest_1172.xsd");
    }

    /**
     * TEST :branch : RegexTest_1173
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1173() throws Exception {
        checkSignature("RegexTest_1173.xsd");
    }

    /**
     * TEST :branch : RegexTest_1174
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1174() throws Exception {
        checkSignature("RegexTest_1174.xsd");
    }

    /**
     * TEST :branch : RegexTest_1175
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1175() throws Exception {
        checkSignature("RegexTest_1175.xsd");
    }

    /**
     * TEST :branch : RegexTest_1176
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1176() throws Exception {
        checkSignature("RegexTest_1176.xsd");
    }

    /**
     * TEST :branch : RegexTest_1177
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1177() throws Exception {
        checkSignature("RegexTest_1177.xsd");
    }

    /**
     * TEST :branch : RegexTest_1178
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1178() throws Exception {
        checkSignature("RegexTest_1178.xsd");
    }

    /**
     * TEST :branch : RegexTest_1179
     */
    @Test
    @Tag("positive")
    public void RegexTest_1179() {
        assertCompiles("RegexTest_1179.xsd");
    }

    /**
     * TEST :branch : RegexTest_118
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_118() throws Exception {
        checkSignature("RegexTest_118.xsd");
    }

    /**
     * TEST :branch : RegexTest_1180
     */
    @Test
    @Tag("positive")
    public void RegexTest_1180() {
        assertCompiles("RegexTest_1180.xsd");
    }

    /**
     * TEST :branch : RegexTest_1181
     */
    @Test
    @Tag("positive")
    public void RegexTest_1181() {
        assertCompiles("RegexTest_1181.xsd");
    }

    /**
     * TEST :branch : RegexTest_1182
     */
    @Test
    @Tag("positive")
    public void RegexTest_1182() {
        assertCompiles("RegexTest_1182.xsd");
    }

    /**
     * TEST :branch : RegexTest_1183
     */
    @Test
    @Tag("negative")
    public void RegexTest_1183() {
        assertCompilationFails("RegexTest_1183.xsd");
    }

    /**
     * TEST :branch : RegexTest_1184
     */
    @Test
    @Tag("positive")
    public void RegexTest_1184() {
        assertCompiles("RegexTest_1184.xsd");
    }

    /**
     * TEST :branch : RegexTest_1185
     */
    @Test
    @Tag("positive")
    public void RegexTest_1185() {
        assertCompiles("RegexTest_1185.xsd");
    }

    /**
     * TEST :branch : RegexTest_1186
     */
    @Test
    @Tag("positive")
    public void RegexTest_1186() {
        assertCompiles("RegexTest_1186.xsd");
    }

    /**
     * TEST :branch : RegexTest_1187
     */
    @Test
    @Tag("positive")
    public void RegexTest_1187() {
        assertCompiles("RegexTest_1187.xsd");
    }

    /**
     * TEST :branch : RegexTest_1188
     */
    @Test
    @Tag("positive")
    public void RegexTest_1188() {
        assertCompiles("RegexTest_1188.xsd");
    }

    /**
     * TEST :branch : RegexTest_1189
     */
    @Test
    @Tag("positive")
    public void RegexTest_1189() {
        assertCompiles("RegexTest_1189.xsd");
    }

    /**
     * TEST :branch : RegexTest_119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_119() throws Exception {
        checkSignature("RegexTest_119.xsd");
    }

    /**
     * TEST :branch : RegexTest_1190
     */
    @Test
    @Tag("positive")
    public void RegexTest_1190() {
        assertCompiles("RegexTest_1190.xsd");
    }
}
