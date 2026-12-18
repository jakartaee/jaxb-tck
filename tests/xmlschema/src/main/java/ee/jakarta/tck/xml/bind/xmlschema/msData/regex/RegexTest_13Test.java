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
public class RegexTest_13Test extends MultiSchemaTestSupport {

    public RegexTest_13Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_782
     */
    @Test
    @Tag("positive")
    public void RegexTest_782() {
        assertCompiles("RegexTest_782.xsd");
    }

    /**
     * TEST :branch : RegexTest_783
     */
    @Test
    @Tag("positive")
    public void RegexTest_783() {
        assertCompiles("RegexTest_783.xsd");
    }

    /**
     * TEST :branch : RegexTest_784
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_784() throws Exception {
        checkSignature("RegexTest_784.xsd");
    }

    /**
     * TEST :branch : RegexTest_785
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_785() throws Exception {
        checkSignature("RegexTest_785.xsd");
    }

    /**
     * TEST :branch : RegexTest_786
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_786() throws Exception {
        checkSignature("RegexTest_786.xsd");
    }

    /**
     * TEST :branch : RegexTest_787
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_787() throws Exception {
        checkSignature("RegexTest_787.xsd");
    }

    /**
     * TEST :branch : RegexTest_788
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_788() throws Exception {
        checkSignature("RegexTest_788.xsd");
    }

    /**
     * TEST :branch : RegexTest_789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_789() throws Exception {
        checkSignature("RegexTest_789.xsd");
    }

    /**
     * TEST :branch : RegexTest_79
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_79() throws Exception {
        checkSignature("RegexTest_79.xsd");
    }

    /**
     * TEST :branch : RegexTest_790
     */
    @Test
    @Tag("positive")
    public void RegexTest_790() {
        assertCompiles("RegexTest_790.xsd");
    }

    /**
     * TEST :branch : RegexTest_791
     */
    @Test
    @Tag("positive")
    public void RegexTest_791() {
        assertCompiles("RegexTest_791.xsd");
    }

    /**
     * TEST :branch : RegexTest_792
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_792() throws Exception {
        checkSignature("RegexTest_792.xsd");
    }

    /**
     * TEST :branch : RegexTest_793
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_793() throws Exception {
        checkSignature("RegexTest_793.xsd");
    }

    /**
     * TEST :branch : RegexTest_794
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_794() throws Exception {
        checkSignature("RegexTest_794.xsd");
    }

    /**
     * TEST :branch : RegexTest_795
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_795() throws Exception {
        checkSignature("RegexTest_795.xsd");
    }

    /**
     * TEST :branch : RegexTest_796
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_796() throws Exception {
        checkSignature("RegexTest_796.xsd");
    }

    /**
     * TEST :branch : RegexTest_797
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_797() throws Exception {
        checkSignature("RegexTest_797.xsd");
    }

    /**
     * TEST :branch : RegexTest_798
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_798() throws Exception {
        checkSignature("RegexTest_798.xsd");
    }

    /**
     * TEST :branch : RegexTest_799
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_799() throws Exception {
        checkSignature("RegexTest_799.xsd");
    }

    /**
     * TEST :branch : RegexTest_8
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_8() throws Exception {
        checkSignature("RegexTest_8.xsd");
    }

    /**
     * TEST :branch : RegexTest_80
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_80() throws Exception {
        checkSignature("RegexTest_80.xsd");
    }

    /**
     * Legacy test case: RegexTest_80.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_80_document() throws Exception {
        validDocument("RegexTest_80.xsd", "RegexTest_80.xml", "regextest_80-RegexTest_80.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_80_validationCheck() throws Exception {
        validationCheck("RegexTest_80.xsd", "RegexTest_80.xml");
    }

    /**
     * TEST :branch : RegexTest_800
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_800() throws Exception {
        checkSignature("RegexTest_800.xsd");
    }

    /**
     * TEST :branch : RegexTest_801
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_801() throws Exception {
        checkSignature("RegexTest_801.xsd");
    }

    /**
     * TEST :branch : RegexTest_802
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_802() throws Exception {
        checkSignature("RegexTest_802.xsd");
    }

    /**
     * TEST :branch : RegexTest_803
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_803() throws Exception {
        checkSignature("RegexTest_803.xsd");
    }

    /**
     * TEST :branch : RegexTest_804
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_804() throws Exception {
        checkSignature("RegexTest_804.xsd");
    }

    /**
     * TEST :branch : RegexTest_805
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_805() throws Exception {
        checkSignature("RegexTest_805.xsd");
    }

    /**
     * TEST :branch : RegexTest_806
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_806() throws Exception {
        checkSignature("RegexTest_806.xsd");
    }

    /**
     * TEST :branch : RegexTest_807
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_807() throws Exception {
        checkSignature("RegexTest_807.xsd");
    }

    /**
     * TEST :branch : RegexTest_808
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_808() throws Exception {
        checkSignature("RegexTest_808.xsd");
    }

    /**
     * TEST :branch : RegexTest_809
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_809() throws Exception {
        checkSignature("RegexTest_809.xsd");
    }

    /**
     * TEST :branch : RegexTest_81
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_81() throws Exception {
        checkSignature("RegexTest_81.xsd");
    }

    /**
     * Legacy test case: RegexTest_81.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_81_document() throws Exception {
        validDocument("RegexTest_81.xsd", "RegexTest_81.xml", "regextest_81-RegexTest_81.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_81_validationCheck() throws Exception {
        validationCheck("RegexTest_81.xsd", "RegexTest_81.xml");
    }

    /**
     * TEST :branch : RegexTest_810
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_810() throws Exception {
        checkSignature("RegexTest_810.xsd");
    }

    /**
     * TEST :branch : RegexTest_811
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_811() throws Exception {
        checkSignature("RegexTest_811.xsd");
    }

    /**
     * TEST :branch : RegexTest_812
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_812() throws Exception {
        checkSignature("RegexTest_812.xsd");
    }

    /**
     * TEST :branch : RegexTest_813
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_813() throws Exception {
        checkSignature("RegexTest_813.xsd");
    }

    /**
     * TEST :branch : RegexTest_814
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_814() throws Exception {
        checkSignature("RegexTest_814.xsd");
    }

    /**
     * TEST :branch : RegexTest_815
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_815() throws Exception {
        checkSignature("RegexTest_815.xsd");
    }

    /**
     * TEST :branch : RegexTest_816
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_816() throws Exception {
        checkSignature("RegexTest_816.xsd");
    }

    /**
     * TEST :branch : RegexTest_817
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_817() throws Exception {
        checkSignature("RegexTest_817.xsd");
    }

    /**
     * TEST :branch : RegexTest_818
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_818() throws Exception {
        checkSignature("RegexTest_818.xsd");
    }

    /**
     * TEST :branch : RegexTest_819
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_819() throws Exception {
        checkSignature("RegexTest_819.xsd");
    }

    /**
     * TEST :branch : RegexTest_820
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_820() throws Exception {
        checkSignature("RegexTest_820.xsd");
    }

    /**
     * TEST :branch : RegexTest_821
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_821() throws Exception {
        checkSignature("RegexTest_821.xsd");
    }

    /**
     * TEST :branch : RegexTest_822
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_822() throws Exception {
        checkSignature("RegexTest_822.xsd");
    }

    /**
     * TEST :branch : RegexTest_823
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_823() throws Exception {
        checkSignature("RegexTest_823.xsd");
    }

    /**
     * TEST :branch : RegexTest_824
     */
    @Test
    @Tag("positive")
    public void RegexTest_824() {
        assertCompiles("RegexTest_824.xsd");
    }

    /**
     * TEST :branch : RegexTest_825
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_825() throws Exception {
        checkSignature("RegexTest_825.xsd");
    }

    /**
     * TEST :branch : RegexTest_826
     */
    @Test
    @Tag("positive")
    public void RegexTest_826() {
        assertCompiles("RegexTest_826.xsd");
    }

    /**
     * TEST :branch : RegexTest_827
     */
    @Test
    @Tag("positive")
    public void RegexTest_827() {
        assertCompiles("RegexTest_827.xsd");
    }

    /**
     * TEST :branch : RegexTest_828
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_828() throws Exception {
        checkSignature("RegexTest_828.xsd");
    }

    /**
     * TEST :branch : RegexTest_829
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_829() throws Exception {
        checkSignature("RegexTest_829.xsd");
    }

    /**
     * TEST :branch : RegexTest_830
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_830() throws Exception {
        checkSignature("RegexTest_830.xsd");
    }

    /**
     * TEST :branch : RegexTest_831
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_831() throws Exception {
        checkSignature("RegexTest_831.xsd");
    }

    /**
     * TEST :branch : RegexTest_832
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_832() throws Exception {
        checkSignature("RegexTest_832.xsd");
    }

    /**
     * TEST :branch : RegexTest_833
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_833() throws Exception {
        checkSignature("RegexTest_833.xsd");
    }

    /**
     * TEST :branch : RegexTest_834
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_834() throws Exception {
        checkSignature("RegexTest_834.xsd");
    }

    /**
     * TEST :branch : RegexTest_835
     */
    @Test
    @Tag("positive")
    public void RegexTest_835() {
        assertCompiles("RegexTest_835.xsd");
    }

    /**
     * TEST :branch : RegexTest_836
     */
    @Test
    @Tag("positive")
    public void RegexTest_836() {
        assertCompiles("RegexTest_836.xsd");
    }

    /**
     * TEST :branch : RegexTest_837
     */
    @Test
    @Tag("positive")
    public void RegexTest_837() {
        assertCompiles("RegexTest_837.xsd");
    }

    /**
     * TEST :branch : RegexTest_841
     */
    @Test
    @Tag("positive")
    public void RegexTest_841() {
        assertCompiles("RegexTest_841.xsd");
    }

    /**
     * TEST :branch : RegexTest_842
     */
    @Test
    @Tag("positive")
    public void RegexTest_842() {
        assertCompiles("RegexTest_842.xsd");
    }

    /**
     * TEST :branch : RegexTest_843
     */
    @Test
    @Tag("positive")
    public void RegexTest_843() {
        assertCompiles("RegexTest_843.xsd");
    }

    /**
     * TEST :branch : RegexTest_844
     */
    @Test
    @Tag("positive")
    public void RegexTest_844() {
        assertCompiles("RegexTest_844.xsd");
    }

    /**
     * TEST :branch : RegexTest_845
     */
    @Test
    @Tag("positive")
    public void RegexTest_845() {
        assertCompiles("RegexTest_845.xsd");
    }

    /**
     * TEST :branch : RegexTest_846
     */
    @Test
    @Tag("positive")
    public void RegexTest_846() {
        assertCompiles("RegexTest_846.xsd");
    }

    /**
     * TEST :branch : RegexTest_847
     */
    @Test
    @Tag("positive")
    public void RegexTest_847() {
        assertCompiles("RegexTest_847.xsd");
    }

    /**
     * TEST :branch : RegexTest_848
     */
    @Test
    @Tag("positive")
    public void RegexTest_848() {
        assertCompiles("RegexTest_848.xsd");
    }

    /**
     * TEST :branch : RegexTest_849
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_849() throws Exception {
        checkSignature("RegexTest_849.xsd");
    }

    /**
     * TEST :branch : RegexTest_850
     */
    @Test
    @Tag("negative")
    public void RegexTest_850() {
        assertCompilationFails("RegexTest_850.xsd");
    }

    /**
     * TEST :branch : RegexTest_851
     */
    @Test
    @Tag("positive")
    public void RegexTest_851() {
        assertCompiles("RegexTest_851.xsd");
    }

    /**
     * TEST :branch : RegexTest_852
     */
    @Test
    @Tag("positive")
    public void RegexTest_852() {
        assertCompiles("RegexTest_852.xsd");
    }

    /**
     * TEST :branch : RegexTest_853
     */
    @Test
    @Tag("positive")
    public void RegexTest_853() {
        assertCompiles("RegexTest_853.xsd");
    }

    /**
     * TEST :branch : RegexTest_854
     */
    @Test
    @Tag("positive")
    public void RegexTest_854() {
        assertCompiles("RegexTest_854.xsd");
    }

    /**
     * TEST :branch : RegexTest_855
     */
    @Test
    @Tag("positive")
    public void RegexTest_855() {
        assertCompiles("RegexTest_855.xsd");
    }

    /**
     * TEST :branch : RegexTest_856
     */
    @Test
    @Tag("positive")
    public void RegexTest_856() {
        assertCompiles("RegexTest_856.xsd");
    }

    /**
     * TEST :branch : RegexTest_857
     */
    @Test
    @Tag("positive")
    public void RegexTest_857() {
        assertCompiles("RegexTest_857.xsd");
    }

    /**
     * TEST :branch : RegexTest_858
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_858() throws Exception {
        checkSignature("RegexTest_858.xsd");
    }

    /**
     * TEST :branch : RegexTest_859
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_859() throws Exception {
        checkSignature("RegexTest_859.xsd");
    }

    /**
     * TEST :branch : RegexTest_861
     */
    @Test
    @Tag("positive")
    public void RegexTest_861() {
        assertCompiles("RegexTest_861.xsd");
    }

    /**
     * TEST :branch : RegexTest_862
     */
    @Test
    @Tag("positive")
    public void RegexTest_862() {
        assertCompiles("RegexTest_862.xsd");
    }

    /**
     * TEST :branch : RegexTest_863
     */
    @Test
    @Tag("positive")
    public void RegexTest_863() {
        assertCompiles("RegexTest_863.xsd");
    }

    /**
     * TEST :branch : RegexTest_864
     */
    @Test
    @Tag("positive")
    public void RegexTest_864() {
        assertCompiles("RegexTest_864.xsd");
    }

    /**
     * TEST :branch : RegexTest_865
     */
    @Test
    @Tag("positive")
    public void RegexTest_865() {
        assertCompiles("RegexTest_865.xsd");
    }

    /**
     * TEST :branch : RegexTest_866
     */
    @Test
    @Tag("positive")
    public void RegexTest_866() {
        assertCompiles("RegexTest_866.xsd");
    }

    /**
     * TEST :branch : RegexTest_867
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_867() throws Exception {
        checkSignature("RegexTest_867.xsd");
    }

    /**
     * TEST :branch : RegexTest_868
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_868() throws Exception {
        checkSignature("RegexTest_868.xsd");
    }

    /**
     * TEST :branch : RegexTest_869
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_869() throws Exception {
        checkSignature("RegexTest_869.xsd");
    }

    /**
     * TEST :branch : RegexTest_870
     */
    @Test
    @Tag("positive")
    public void RegexTest_870() {
        assertCompiles("RegexTest_870.xsd");
    }

    /**
     * TEST :branch : RegexTest_879
     */
    @Test
    @Tag("positive")
    public void RegexTest_879() {
        assertCompiles("RegexTest_879.xsd");
    }

    /**
     * TEST :branch : RegexTest_880
     */
    @Test
    @Tag("positive")
    public void RegexTest_880() {
        assertCompiles("RegexTest_880.xsd");
    }

    /**
     * TEST :branch : RegexTest_882
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_882() throws Exception {
        checkSignature("RegexTest_882.xsd");
    }

    /**
     * TEST :branch : RegexTest_883
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_883() throws Exception {
        checkSignature("RegexTest_883.xsd");
    }

    /**
     * TEST :branch : RegexTest_884
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_884() throws Exception {
        checkSignature("RegexTest_884.xsd");
    }

    /**
     * TEST :branch : RegexTest_885
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_885() throws Exception {
        checkSignature("RegexTest_885.xsd");
    }

    /**
     * TEST :branch : RegexTest_886
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_886() throws Exception {
        checkSignature("RegexTest_886.xsd");
    }
}
