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
public class RegexTest_12Test extends MultiSchemaTestSupport {

    public RegexTest_12Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_696
     */
    @Test
    @Tag("positive")
    public void RegexTest_696() {
        assertCompiles("RegexTest_696.xsd");
    }

    /**
     * TEST :branch : RegexTest_697
     */
    @Test
    @Tag("positive")
    public void RegexTest_697() {
        assertCompiles("RegexTest_697.xsd");
    }

    /**
     * TEST :branch : RegexTest_698
     */
    @Test
    @Tag("positive")
    public void RegexTest_698() {
        assertCompiles("RegexTest_698.xsd");
    }

    /**
     * TEST :branch : RegexTest_699
     */
    @Test
    @Tag("negative")
    public void RegexTest_699() {
        assertCompilationFails("RegexTest_699.xsd");
    }

    /**
     * TEST :branch : RegexTest_7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_7() throws Exception {
        checkSignature("RegexTest_7.xsd");
    }

    /**
     * TEST :branch : RegexTest_70
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_70() throws Exception {
        checkSignature("RegexTest_70.xsd");
    }

    /**
     * TEST :branch : RegexTest_700
     */
    @Test
    @Tag("positive")
    public void RegexTest_700() {
        assertCompiles("RegexTest_700.xsd");
    }

    /**
     * TEST :branch : RegexTest_701
     */
    @Test
    @Tag("positive")
    public void RegexTest_701() {
        assertCompiles("RegexTest_701.xsd");
    }

    /**
     * TEST :branch : RegexTest_702
     */
    @Test
    @Tag("positive")
    public void RegexTest_702() {
        assertCompiles("RegexTest_702.xsd");
    }

    /**
     * TEST :branch : RegexTest_703
     */
    @Test
    @Tag("positive")
    public void RegexTest_703() {
        assertCompiles("RegexTest_703.xsd");
    }

    /**
     * TEST :branch : RegexTest_704
     */
    @Test
    @Tag("positive")
    public void RegexTest_704() {
        assertCompiles("RegexTest_704.xsd");
    }

    /**
     * TEST :branch : RegexTest_705
     */
    @Test
    @Tag("positive")
    public void RegexTest_705() {
        assertCompiles("RegexTest_705.xsd");
    }

    /**
     * TEST :branch : RegexTest_706
     */
    @Test
    @Tag("positive")
    public void RegexTest_706() {
        assertCompiles("RegexTest_706.xsd");
    }

    /**
     * TEST :branch : RegexTest_707
     */
    @Test
    @Tag("positive")
    public void RegexTest_707() {
        assertCompiles("RegexTest_707.xsd");
    }

    /**
     * TEST :branch : RegexTest_708
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_708() throws Exception {
        checkSignature("RegexTest_708.xsd");
    }

    /**
     * TEST :branch : RegexTest_709
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_709() throws Exception {
        checkSignature("RegexTest_709.xsd");
    }

    /**
     * TEST :branch : RegexTest_71
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_71() throws Exception {
        checkSignature("RegexTest_71.xsd");
    }

    /**
     * TEST :branch : RegexTest_710
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_710() throws Exception {
        checkSignature("RegexTest_710.xsd");
    }

    /**
     * TEST :branch : RegexTest_711
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_711() throws Exception {
        checkSignature("RegexTest_711.xsd");
    }

    /**
     * TEST :branch : RegexTest_712
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_712() throws Exception {
        checkSignature("RegexTest_712.xsd");
    }

    /**
     * TEST :branch : RegexTest_713
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_713() throws Exception {
        checkSignature("RegexTest_713.xsd");
    }

    /**
     * TEST :branch : RegexTest_714
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_714() throws Exception {
        checkSignature("RegexTest_714.xsd");
    }

    /**
     * TEST :branch : RegexTest_715
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_715() throws Exception {
        checkSignature("RegexTest_715.xsd");
    }

    /**
     * TEST :branch : RegexTest_716
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_716() throws Exception {
        checkSignature("RegexTest_716.xsd");
    }

    /**
     * TEST :branch : RegexTest_717
     */
    @Test
    @Tag("positive")
    public void RegexTest_717() {
        assertCompiles("RegexTest_717.xsd");
    }

    /**
     * TEST :branch : RegexTest_718
     */
    @Test
    @Tag("positive")
    public void RegexTest_718() {
        assertCompiles("RegexTest_718.xsd");
    }

    /**
     * TEST :branch : RegexTest_719
     */
    @Test
    @Tag("positive")
    public void RegexTest_719() {
        assertCompiles("RegexTest_719.xsd");
    }

    /**
     * TEST :branch : RegexTest_72
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_72() throws Exception {
        checkSignature("RegexTest_72.xsd");
    }

    /**
     * Legacy test case: RegexTest_72.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_72_document() throws Exception {
        validDocument("RegexTest_72.xsd", "RegexTest_72.xml", "regextest_72-RegexTest_72.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_72_validationCheck() throws Exception {
        validationCheck("RegexTest_72.xsd", "RegexTest_72.xml");
    }

    /**
     * TEST :branch : RegexTest_720
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_720() throws Exception {
        checkSignature("RegexTest_720.xsd");
    }

    /**
     * TEST :branch : RegexTest_721
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_721() throws Exception {
        checkSignature("RegexTest_721.xsd");
    }

    /**
     * TEST :branch : RegexTest_722
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_722() throws Exception {
        checkSignature("RegexTest_722.xsd");
    }

    /**
     * TEST :branch : RegexTest_723
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_723() throws Exception {
        checkSignature("RegexTest_723.xsd");
    }

    /**
     * TEST :branch : RegexTest_724
     */
    @Test
    @Tag("positive")
    public void RegexTest_724() {
        assertCompiles("RegexTest_724.xsd");
    }

    /**
     * TEST :branch : RegexTest_725
     */
    @Test
    @Tag("positive")
    public void RegexTest_725() {
        assertCompiles("RegexTest_725.xsd");
    }

    /**
     * TEST :branch : RegexTest_726
     */
    @Test
    @Tag("positive")
    public void RegexTest_726() {
        assertCompiles("RegexTest_726.xsd");
    }

    /**
     * TEST :branch : RegexTest_727
     */
    @Test
    @Tag("positive")
    public void RegexTest_727() {
        assertCompiles("RegexTest_727.xsd");
    }

    /**
     * TEST :branch : RegexTest_728
     */
    @Test
    @Tag("positive")
    public void RegexTest_728() {
        assertCompiles("RegexTest_728.xsd");
    }

    /**
     * TEST :branch : RegexTest_729
     */
    @Test
    @Tag("positive")
    public void RegexTest_729() {
        assertCompiles("RegexTest_729.xsd");
    }

    /**
     * TEST :branch : RegexTest_73
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_73() throws Exception {
        checkSignature("RegexTest_73.xsd");
    }

    /**
     * Legacy test case: RegexTest_73.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_73_document() throws Exception {
        validDocument("RegexTest_73.xsd", "RegexTest_73.xml", "regextest_73-RegexTest_73.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_73_validationCheck() throws Exception {
        validationCheck("RegexTest_73.xsd", "RegexTest_73.xml");
    }

    /**
     * TEST :branch : RegexTest_730
     */
    @Test
    @Tag("positive")
    public void RegexTest_730() {
        assertCompiles("RegexTest_730.xsd");
    }

    /**
     * TEST :branch : RegexTest_731
     */
    @Test
    @Tag("positive")
    public void RegexTest_731() {
        assertCompiles("RegexTest_731.xsd");
    }

    /**
     * TEST :branch : RegexTest_732
     */
    @Test
    @Tag("positive")
    public void RegexTest_732() {
        assertCompiles("RegexTest_732.xsd");
    }

    /**
     * TEST :branch : RegexTest_733
     */
    @Test
    @Tag("positive")
    public void RegexTest_733() {
        assertCompiles("RegexTest_733.xsd");
    }

    /**
     * TEST :branch : RegexTest_734
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_734() throws Exception {
        checkSignature("RegexTest_734.xsd");
    }

    /**
     * TEST :branch : RegexTest_735
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_735() throws Exception {
        checkSignature("RegexTest_735.xsd");
    }

    /**
     * TEST :branch : RegexTest_736
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_736() throws Exception {
        checkSignature("RegexTest_736.xsd");
    }

    /**
     * TEST :branch : RegexTest_737
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_737() throws Exception {
        checkSignature("RegexTest_737.xsd");
    }

    /**
     * TEST :branch : RegexTest_738
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_738() throws Exception {
        checkSignature("RegexTest_738.xsd");
    }

    /**
     * TEST :branch : RegexTest_739
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_739() throws Exception {
        checkSignature("RegexTest_739.xsd");
    }

    /**
     * TEST :branch : RegexTest_74
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_74() throws Exception {
        checkSignature("RegexTest_74.xsd");
    }

    /**
     * TEST :branch : RegexTest_740
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_740() throws Exception {
        checkSignature("RegexTest_740.xsd");
    }

    /**
     * TEST :branch : RegexTest_741
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_741() throws Exception {
        checkSignature("RegexTest_741.xsd");
    }

    /**
     * TEST :branch : RegexTest_742
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_742() throws Exception {
        checkSignature("RegexTest_742.xsd");
    }

    /**
     * TEST :branch : RegexTest_743
     */
    @Test
    @Tag("positive")
    public void RegexTest_743() {
        assertCompiles("RegexTest_743.xsd");
    }

    /**
     * TEST :branch : RegexTest_744
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_744() throws Exception {
        checkSignature("RegexTest_744.xsd");
    }

    /**
     * TEST :branch : RegexTest_745
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_745() throws Exception {
        checkSignature("RegexTest_745.xsd");
    }

    /**
     * TEST :branch : RegexTest_746
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_746() throws Exception {
        checkSignature("RegexTest_746.xsd");
    }

    /**
     * TEST :branch : RegexTest_747
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_747() throws Exception {
        checkSignature("RegexTest_747.xsd");
    }

    /**
     * TEST :branch : RegexTest_748
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_748() throws Exception {
        checkSignature("RegexTest_748.xsd");
    }

    /**
     * TEST :branch : RegexTest_749
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_749() throws Exception {
        checkSignature("RegexTest_749.xsd");
    }

    /**
     * TEST :branch : RegexTest_75
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_75() throws Exception {
        checkSignature("RegexTest_75.xsd");
    }

    /**
     * TEST :branch : RegexTest_750
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_750() throws Exception {
        checkSignature("RegexTest_750.xsd");
    }

    /**
     * TEST :branch : RegexTest_751
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_751() throws Exception {
        checkSignature("RegexTest_751.xsd");
    }

    /**
     * TEST :branch : RegexTest_752
     */
    @Test
    @Tag("negative")
    public void RegexTest_752() {
        assertCompilationFails("RegexTest_752.xsd");
    }

    /**
     * TEST :branch : RegexTest_753
     */
    @Test
    @Tag("negative")
    public void RegexTest_753() {
        assertCompilationFails("RegexTest_753.xsd");
    }

    /**
     * TEST :branch : RegexTest_754
     */
    @Test
    @Tag("negative")
    public void RegexTest_754() {
        assertCompilationFails("RegexTest_754.xsd");
    }

    /**
     * TEST :branch : RegexTest_755
     */
    @Test
    @Tag("positive")
    public void RegexTest_755() {
        assertCompiles("RegexTest_755.xsd");
    }

    /**
     * TEST :branch : RegexTest_756
     */
    @Test
    @Tag("positive")
    public void RegexTest_756() {
        assertCompiles("RegexTest_756.xsd");
    }

    /**
     * TEST :branch : RegexTest_757
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_757() throws Exception {
        checkSignature("RegexTest_757.xsd");
    }

    /**
     * TEST :branch : RegexTest_758
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_758() throws Exception {
        checkSignature("RegexTest_758.xsd");
    }

    /**
     * TEST :branch : RegexTest_759
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_759() throws Exception {
        checkSignature("RegexTest_759.xsd");
    }

    /**
     * TEST :branch : RegexTest_76
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_76() throws Exception {
        checkSignature("RegexTest_76.xsd");
    }

    /**
     * TEST :branch : RegexTest_760
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_760() throws Exception {
        checkSignature("RegexTest_760.xsd");
    }

    /**
     * TEST :branch : RegexTest_761
     */
    @Test
    @Tag("positive")
    public void RegexTest_761() {
        assertCompiles("RegexTest_761.xsd");
    }

    /**
     * TEST :branch : RegexTest_762
     */
    @Test
    @Tag("positive")
    public void RegexTest_762() {
        assertCompiles("RegexTest_762.xsd");
    }

    /**
     * TEST :branch : RegexTest_763
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_763() throws Exception {
        checkSignature("RegexTest_763.xsd");
    }

    /**
     * TEST :branch : RegexTest_764
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_764() throws Exception {
        checkSignature("RegexTest_764.xsd");
    }

    /**
     * TEST :branch : RegexTest_765
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_765() throws Exception {
        checkSignature("RegexTest_765.xsd");
    }

    /**
     * TEST :branch : RegexTest_766
     */
    @Test
    @Tag("negative")
    public void RegexTest_766() {
        assertCompilationFails("RegexTest_766.xsd");
    }

    /**
     * TEST :branch : RegexTest_767
     */
    @Test
    @Tag("negative")
    public void RegexTest_767() {
        assertCompilationFails("RegexTest_767.xsd");
    }

    /**
     * TEST :branch : RegexTest_768
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_768() throws Exception {
        checkSignature("RegexTest_768.xsd");
    }

    /**
     * TEST :branch : RegexTest_769
     */
    @Test
    @Tag("negative")
    public void RegexTest_769() {
        assertCompilationFails("RegexTest_769.xsd");
    }

    /**
     * TEST :branch : RegexTest_77
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_77() throws Exception {
        checkSignature("RegexTest_77.xsd");
    }

    /**
     * TEST :branch : RegexTest_770
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_770() throws Exception {
        checkSignature("RegexTest_770.xsd");
    }

    /**
     * TEST :branch : RegexTest_771
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_771() throws Exception {
        checkSignature("RegexTest_771.xsd");
    }

    /**
     * TEST :branch : RegexTest_772
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_772() throws Exception {
        checkSignature("RegexTest_772.xsd");
    }

    /**
     * TEST :branch : RegexTest_773
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_773() throws Exception {
        checkSignature("RegexTest_773.xsd");
    }

    /**
     * TEST :branch : RegexTest_774
     */
    @Test
    @Tag("negative")
    public void RegexTest_774() {
        assertCompilationFails("RegexTest_774.xsd");
    }

    /**
     * TEST :branch : RegexTest_775
     */
    @Test
    @Tag("negative")
    public void RegexTest_775() {
        assertCompilationFails("RegexTest_775.xsd");
    }

    /**
     * TEST :branch : RegexTest_776
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_776() throws Exception {
        checkSignature("RegexTest_776.xsd");
    }

    /**
     * TEST :branch : RegexTest_777
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_777() throws Exception {
        checkSignature("RegexTest_777.xsd");
    }

    /**
     * TEST :branch : RegexTest_778
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_778() throws Exception {
        checkSignature("RegexTest_778.xsd");
    }

    /**
     * TEST :branch : RegexTest_779
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_779() throws Exception {
        checkSignature("RegexTest_779.xsd");
    }

    /**
     * TEST :branch : RegexTest_78
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_78() throws Exception {
        checkSignature("RegexTest_78.xsd");
    }

    /**
     * TEST :branch : RegexTest_780
     */
    @Test
    @Tag("negative")
    public void RegexTest_780() {
        assertCompilationFails("RegexTest_780.xsd");
    }

    /**
     * TEST :branch : RegexTest_781
     */
    @Test
    @Tag("positive")
    public void RegexTest_781() {
        assertCompiles("RegexTest_781.xsd");
    }
}
