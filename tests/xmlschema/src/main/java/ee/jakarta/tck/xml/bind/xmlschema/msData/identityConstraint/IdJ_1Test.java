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

package ee.jakarta.tck.xml.bind.xmlschema.msData.identityConstraint;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/identityConstraint/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class IdJ_1Test extends MultiSchemaTestSupport {

    public IdJ_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ001() {
        assertCompilationFails("idJ001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ002() {
        assertCompilationFails("idJ002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='attribute::' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ003() {
        assertCompilationFails("idJ003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ004() {
        assertCompiles("idJ004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='/' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ005() {
        assertCompilationFails("idJ005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='//' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ006() {
        assertCompilationFails("idJ006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='|' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ007() {
        assertCompilationFails("idJ007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='| qname' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ008() {
        assertCompilationFails("idJ008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ009() {
        assertCompiles("idJ009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='child::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ010() {
        assertCompiles("idJ010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname' , selector contains * . Prefix is
     * undefined
     */
    @Test
    @Tag("negative")
    public void idJ011() {
        assertCompilationFails("idJ011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ012() {
        assertCompiles("idJ012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ013() {
        assertCompiles("idJ013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='child::ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ014() {
        assertCompiles("idJ014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname :*' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ015() {
        assertCompilationFails("idJ015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname: *' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ016() {
        assertCompilationFails("idJ016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname : *' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ017() {
        assertCompilationFails("idJ017.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath=' ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ018() {
        assertCompiles("idJ018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ019() {
        assertCompiles("idJ019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='attribute::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ020() {
        assertCompiles("idJ020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64; *' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ021() {
        assertCompiles("idJ021.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ022() {
        assertCompiles("idJ022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='attribute::*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ023() {
        assertCompiles("idJ023.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ024() {
        assertCompiles("idJ024.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.///&#64;*' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ025() {
        assertCompilationFails("idJ025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ026() {
        assertCompilationFails("idJ026.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ027() {
        assertCompiles("idJ027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.// .' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ028() {
        assertCompiles("idJ028.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. //.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ029() {
        assertCompiles("idJ029.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='./ /.' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ030() {
        assertCompilationFails("idJ030.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath=' .//.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ031() {
        assertCompiles("idJ031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='attribute: :qname' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ032() {
        assertCompilationFails("idJ032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='attribute ::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ033() {
        assertCompiles("idJ033.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='attribute:: qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ034() {
        assertCompiles("idJ034.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ035() {
        assertCompiles("idJ035.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//.//qname' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ036() {
        assertCompilationFails("idJ036.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ037() {
        assertCompiles("idJ037.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ038() {
        assertCompiles("idJ038.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ039() {
        assertCompiles("idJ039.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ040() {
        assertCompiles("idJ040.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ041() {
        assertCompiles("idJ041.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='./ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ042() {
        assertCompiles("idJ042.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//./.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ043() {
        assertCompiles("idJ043.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//./qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ044() {
        assertCompiles("idJ044.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//./*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ045() {
        assertCompiles("idJ045.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//./ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ046() {
        assertCompiles("idJ046.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//./&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ047() {
        assertCompiles("idJ047.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//./&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ048() {
        assertCompiles("idJ048.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//./&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ049() {
        assertCompiles("idJ049.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname/.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ050() {
        assertCompiles("idJ050.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname1/qname2' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ051() {
        assertCompiles("idJ051.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname1/.//qname2' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ052() {
        assertCompilationFails("idJ052.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname/*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ053() {
        assertCompiles("idJ053.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname/ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ054() {
        assertCompiles("idJ054.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname1/&#64;qname2' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ055() {
        assertCompiles("idJ055.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname1/.//&#64;qname2' , selector contains
     * *
     */
    @Test
    @Tag("negative")
    public void idJ056() {
        assertCompilationFails("idJ056.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname/&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ057() {
        assertCompiles("idJ057.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//qname/&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ058() {
        assertCompiles("idJ058.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ059() {
        assertCompiles("idJ059.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ060() {
        assertCompiles("idJ060.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ061() {
        assertCompiles("idJ061.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*&#47;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ062() {
        assertCompiles("idJ062.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*&#47;&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ063() {
        assertCompiles("idJ063.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*&#47;&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ064() {
        assertCompiles("idJ064.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//*&#47;&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ065() {
        assertCompiles("idJ065.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname:*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ066() {
        assertCompiles("idJ066.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname:*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ067() {
        assertCompiles("idJ067.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname:*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ068() {
        assertCompiles("idJ068.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname1:*&#47;ncname2:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ069() {
        assertCompiles("idJ069.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname:*&#47;&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ070() {
        assertCompiles("idJ070.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname:*&#47;&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ071() {
        assertCompiles("idJ071.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='.//ncname1:*&#47;&#64;ncname2:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ072() {
        assertCompiles("idJ072.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ073() {
        assertCompiles("idJ073.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ074() {
        assertCompiles("idJ074.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | *' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ075() {
        assertCompiles("idJ075.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ076() {
        assertCompiles("idJ076.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | &#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ077() {
        assertCompiles("idJ077.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | &#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ078() {
        assertCompiles("idJ078.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | &#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ079() {
        assertCompiles("idJ079.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ080() {
        assertCompiles("idJ080.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ081() {
        assertCompiles("idJ081.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ082() {
        assertCompiles("idJ082.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ083() {
        assertCompiles("idJ083.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ084() {
        assertCompiles("idJ084.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ085() {
        assertCompiles("idJ085.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ086() {
        assertCompiles("idJ086.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//./.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ087() {
        assertCompiles("idJ087.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//./qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ088() {
        assertCompiles("idJ088.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//./*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ089() {
        assertCompiles("idJ089.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//./ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ090() {
        assertCompiles("idJ090.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//./&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ091() {
        assertCompiles("idJ091.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//./&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ092() {
        assertCompiles("idJ092.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//./&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ093() {
        assertCompiles("idJ093.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname/.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ094() {
        assertCompiles("idJ094.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname1/qname2' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ095() {
        assertCompiles("idJ095.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname/*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ096() {
        assertCompiles("idJ096.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname/ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ097() {
        assertCompiles("idJ097.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname1/&#64;qname2' , selector contains
     * *
     */
    @Test
    @Tag("positive")
    public void idJ098() {
        assertCompiles("idJ098.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname/&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ099() {
        assertCompiles("idJ099.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//qname/&#64;ncname:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ100() {
        assertCompiles("idJ100.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ101() {
        assertCompiles("idJ101.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ102() {
        assertCompiles("idJ102.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ103() {
        assertCompiles("idJ103.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*&#47;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ104() {
        assertCompiles("idJ104.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*&#47;&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ105() {
        assertCompiles("idJ105.xsd");
    }
}
