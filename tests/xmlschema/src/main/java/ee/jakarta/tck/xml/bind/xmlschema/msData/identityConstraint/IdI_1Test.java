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
public class IdI_1Test extends MultiSchemaTestSupport {

    public IdI_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI001() {
        assertCompilationFails("idI001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI002() {
        assertCompiles("idI002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='/' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI003() {
        assertCompilationFails("idI003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='//' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI004() {
        assertCompilationFails("idI004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='|' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI005() {
        assertCompilationFails("idI005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='child::' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI006() {
        assertCompilationFails("idI006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='| qname' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI007() {
        assertCompilationFails("idI007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI008() {
        assertCompiles("idI008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='child::qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI009() {
        assertCompiles("idI009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname' , field contains * . Prefix is
     * undefined
     */
    @Test
    @Tag("negative")
    public void idI010() {
        assertCompilationFails("idI010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI011() {
        assertCompiles("idI011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI012() {
        assertCompiles("idI012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='child::ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI013() {
        assertCompiles("idI013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname :*' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI014() {
        assertCompilationFails("idI014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname: *' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI015() {
        assertCompilationFails("idI015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname : *' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI016() {
        assertCompilationFails("idI016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath=' ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI017() {
        assertCompiles("idI017.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI018() {
        assertCompilationFails("idI018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI019() {
        assertCompiles("idI019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.// .' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI020() {
        assertCompiles("idI020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. //.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI021() {
        assertCompiles("idI021.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='./ /.' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI022() {
        assertCompilationFails("idI022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='child: :qname' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI023() {
        assertCompilationFails("idI023.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='child ::qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI024() {
        assertCompiles("idI024.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='child:: qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI025() {
        assertCompiles("idI025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath=' .//.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI026() {
        assertCompiles("idI026.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI027() {
        assertCompiles("idI027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//.//qname' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI028() {
        assertCompilationFails("idI028.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI029() {
        assertCompiles("idI029.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI030() {
        assertCompiles("idI030.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='./ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI031() {
        assertCompiles("idI031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//./.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI032() {
        assertCompiles("idI032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//./qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI033() {
        assertCompiles("idI033.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//./*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI034() {
        assertCompiles("idI034.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//./ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI035() {
        assertCompiles("idI035.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//qname/.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI036() {
        assertCompiles("idI036.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//qname1/qname2' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI037() {
        assertCompiles("idI037.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//qname1/.//qname2' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI038() {
        assertCompilationFails("idI038.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//qname/*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI039() {
        assertCompiles("idI039.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//qname/ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI040() {
        assertCompiles("idI040.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI041() {
        assertCompiles("idI041.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI042() {
        assertCompiles("idI042.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI043() {
        assertCompiles("idI043.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//*&#47;ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI044() {
        assertCompiles("idI044.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//ncname:*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI045() {
        assertCompiles("idI045.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//ncname:*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI046() {
        assertCompiles("idI046.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//ncname:*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI047() {
        assertCompiles("idI047.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='.//ncname1:*&#47;ncname2:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI048() {
        assertCompiles("idI048.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI049() {
        assertCompiles("idI049.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI050() {
        assertCompiles("idI050.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | *' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI051() {
        assertCompiles("idI051.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI052() {
        assertCompiles("idI052.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI053() {
        assertCompiles("idI053.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI054() {
        assertCompiles("idI054.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI055() {
        assertCompiles("idI055.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI056() {
        assertCompiles("idI056.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//./.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI057() {
        assertCompiles("idI057.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//./qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI058() {
        assertCompiles("idI058.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//./*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI059() {
        assertCompiles("idI059.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//./ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI060() {
        assertCompiles("idI060.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//qname/.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI061() {
        assertCompiles("idI061.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//qname1/qname2' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI062() {
        assertCompiles("idI062.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//qname/*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI063() {
        assertCompiles("idI063.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//qname/ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI064() {
        assertCompiles("idI064.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI065() {
        assertCompiles("idI065.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI066() {
        assertCompiles("idI066.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI067() {
        assertCompiles("idI067.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//*&#47;ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI068() {
        assertCompiles("idI068.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//ncname:*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI069() {
        assertCompiles("idI069.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//ncname:*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI070() {
        assertCompiles("idI070.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//ncname:*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI071() {
        assertCompiles("idI071.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='. | .//ncname1:*&#47;ncname2:*' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI072() {
        assertCompiles("idI072.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI073() {
        assertCompiles("idI073.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI074() {
        assertCompiles("idI074.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | *' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI075() {
        assertCompiles("idI075.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI076() {
        assertCompiles("idI076.xsd");
    }
}
