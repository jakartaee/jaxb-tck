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
public class IdJ_2Test extends MultiSchemaTestSupport {

    public IdJ_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*&#47;&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ106() {
        assertCompiles("idJ106.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//*&#47;&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ107() {
        assertCompiles("idJ107.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname:*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ108() {
        assertCompiles("idJ108.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname:*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ109() {
        assertCompiles("idJ109.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname:*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ110() {
        assertCompiles("idJ110.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname1:*&#47;ncname2:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ111() {
        assertCompiles("idJ111.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname:*&#47;&#64;qname' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ112() {
        assertCompiles("idJ112.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname:*&#47;&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ113() {
        assertCompiles("idJ113.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='. | .//ncname1:*&#47;&#64;ncname2:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ114() {
        assertCompiles("idJ114.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ115() {
        assertCompiles("idJ115.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ116() {
        assertCompiles("idJ116.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | *' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ117() {
        assertCompiles("idJ117.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ118() {
        assertCompiles("idJ118.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | &#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ119() {
        assertCompiles("idJ119.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | &#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ120() {
        assertCompiles("idJ120.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | &#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ121() {
        assertCompiles("idJ121.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;qname1 | &#64;qname' , selector contains
     * *
     */
    @Test
    @Tag("positive")
    public void idJ122() {
        assertCompiles("idJ122.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;qname1 | &#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ123() {
        assertCompiles("idJ123.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;qname1 | &#64;ncname:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ124() {
        assertCompiles("idJ124.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ125() {
        assertCompiles("idJ125.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ126() {
        assertCompiles("idJ126.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ127() {
        assertCompiles("idJ127.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ128() {
        assertCompiles("idJ128.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//./.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ129() {
        assertCompiles("idJ129.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//./qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ130() {
        assertCompiles("idJ130.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//./*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ131() {
        assertCompiles("idJ131.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//./ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ132() {
        assertCompiles("idJ132.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//qname/.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ133() {
        assertCompiles("idJ133.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//qname1/qname2' , selector contains
     * *
     */
    @Test
    @Tag("positive")
    public void idJ134() {
        assertCompiles("idJ134.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//qname/*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ135() {
        assertCompiles("idJ135.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//qname/ncname:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ136() {
        assertCompiles("idJ136.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ137() {
        assertCompiles("idJ137.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ138() {
        assertCompiles("idJ138.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ139() {
        assertCompiles("idJ139.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//*&#47;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ140() {
        assertCompiles("idJ140.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//ncname:*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ141() {
        assertCompiles("idJ141.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//ncname:*&#47;qname' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ142() {
        assertCompiles("idJ142.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//ncname:*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ143() {
        assertCompiles("idJ143.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname1 | .//ncname1:*&#47;ncname2:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ144() {
        assertCompiles("idJ144.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ145() {
        assertCompiles("idJ145.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ146() {
        assertCompiles("idJ146.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | *' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ147() {
        assertCompiles("idJ147.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ148() {
        assertCompiles("idJ148.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | &#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ149() {
        assertCompiles("idJ149.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | &#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ150() {
        assertCompiles("idJ150.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | &#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ151() {
        assertCompiles("idJ151.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;* | qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ152() {
        assertCompiles("idJ152.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;* | *' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ153() {
        assertCompiles("idJ153.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;* | ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ154() {
        assertCompiles("idJ154.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ155() {
        assertCompiles("idJ155.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ156() {
        assertCompiles("idJ156.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ157() {
        assertCompiles("idJ157.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ158() {
        assertCompiles("idJ158.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//./.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ159() {
        assertCompiles("idJ159.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//./qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ160() {
        assertCompiles("idJ160.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//./*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ161() {
        assertCompiles("idJ161.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//./ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ162() {
        assertCompiles("idJ162.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//qname/.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ163() {
        assertCompiles("idJ163.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//qname1/qname2' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ164() {
        assertCompiles("idJ164.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//qname/*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ165() {
        assertCompiles("idJ165.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//qname/ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ166() {
        assertCompiles("idJ166.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ167() {
        assertCompiles("idJ167.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ168() {
        assertCompiles("idJ168.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ169() {
        assertCompiles("idJ169.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//*&#47;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ170() {
        assertCompiles("idJ170.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//ncname:*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ171() {
        assertCompiles("idJ171.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//ncname:*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ172() {
        assertCompiles("idJ172.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//ncname:*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ173() {
        assertCompiles("idJ173.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='* | .//ncname1:*&#47;ncname2:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ174() {
        assertCompiles("idJ174.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ175() {
        assertCompiles("idJ175.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ176() {
        assertCompiles("idJ176.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | *' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ177() {
        assertCompiles("idJ177.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ178() {
        assertCompiles("idJ178.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ179() {
        assertCompiles("idJ179.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ180() {
        assertCompiles("idJ180.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ181() {
        assertCompiles("idJ181.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ182() {
        assertCompiles("idJ182.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//./.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ183() {
        assertCompiles("idJ183.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//./qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ184() {
        assertCompiles("idJ184.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//./*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ185() {
        assertCompiles("idJ185.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//./ncname:*' , selector contains
     * *
     */
    @Test
    @Tag("positive")
    public void idJ186() {
        assertCompiles("idJ186.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//qname/.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ187() {
        assertCompiles("idJ187.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//qname1/qname2' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ188() {
        assertCompiles("idJ188.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//qname/*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ189() {
        assertCompiles("idJ189.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//qname/ncname:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ190() {
        assertCompiles("idJ190.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//*&#47;.' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ191() {
        assertCompiles("idJ191.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//*&#47;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ192() {
        assertCompiles("idJ192.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//*&#47;*' , selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ193() {
        assertCompiles("idJ193.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//*&#47;ncname:*' , selector contains
     * *
     */
    @Test
    @Tag("positive")
    public void idJ194() {
        assertCompiles("idJ194.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//ncname:*&#47;.' , selector contains
     * *
     */
    @Test
    @Tag("positive")
    public void idJ195() {
        assertCompiles("idJ195.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//ncname:*&#47;qname' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ196() {
        assertCompiles("idJ196.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//ncname:*&#47;*' , selector contains
     * *
     */
    @Test
    @Tag("positive")
    public void idJ197() {
        assertCompiles("idJ197.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname:* | .//ncname1:*&#47;ncname2:*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ198() {
        assertCompiles("idJ198.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//ncname:*&#47;&#64;qname' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ199() {
        assertCompiles("idJ199.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname1:* | .//ncname:*&#47;&#64;*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ200() {
        assertCompiles("idJ200.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='ncname:* | .//ncname1:*&#47;&#64;ncname2:*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ201() {
        assertCompiles("idJ201.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;ncname1:* | .//ncname:*&#47;qname' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ202() {
        assertCompiles("idJ202.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;ncname1:* | .//ncname:*&#47;*' , selector
     * contains *
     */
    @Test
    @Tag("positive")
    public void idJ203() {
        assertCompiles("idJ203.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='&#64;ncname:* | .//ncname1:*&#47;ncname2:*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    public void idJ204() {
        assertCompiles("idJ204.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='self::*' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ205() {
        assertCompilationFails("idJ205.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='descendant-or-self::*' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ206() {
        assertCompilationFails("idJ206.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='descendant::*' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ207() {
        assertCompilationFails("idJ207.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='self::node()' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ208() {
        assertCompilationFails("idJ208.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname[type="predicate"]' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ209() {
        assertCompilationFails("idJ209.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field xpath='qname[predicate]' , selector contains *
     */
    @Test
    @Tag("negative")
    public void idJ210() {
        assertCompilationFails("idJ210.xsd");
    }
}
