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
public class IdI_2Test extends MultiSchemaTestSupport {

    public IdI_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI077() {
        assertCompiles("idI077.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI078() {
        assertCompiles("idI078.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI079() {
        assertCompiles("idI079.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI080() {
        assertCompiles("idI080.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//./.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI081() {
        assertCompiles("idI081.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//./qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI082() {
        assertCompiles("idI082.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//./*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI083() {
        assertCompiles("idI083.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//./ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI084() {
        assertCompiles("idI084.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//qname/.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI085() {
        assertCompiles("idI085.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//qname1/qname2' , field contains
     * *
     */
    @Test
    @Tag("positive")
    public void idI086() {
        assertCompiles("idI086.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//qname/*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI087() {
        assertCompiles("idI087.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//qname/ncname:*' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI088() {
        assertCompiles("idI088.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI089() {
        assertCompiles("idI089.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI090() {
        assertCompiles("idI090.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI091() {
        assertCompiles("idI091.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//*&#47;ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI092() {
        assertCompiles("idI092.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//ncname:*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI093() {
        assertCompiles("idI093.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//ncname:*&#47;qname' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI094() {
        assertCompiles("idI094.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//ncname:*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI095() {
        assertCompiles("idI095.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname1 | .//ncname1:*&#47;ncname2:*' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI096() {
        assertCompiles("idI096.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI097() {
        assertCompiles("idI097.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI098() {
        assertCompiles("idI098.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | *' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI099() {
        assertCompiles("idI099.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI100() {
        assertCompiles("idI100.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI101() {
        assertCompiles("idI101.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI102() {
        assertCompiles("idI102.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI103() {
        assertCompiles("idI103.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI104() {
        assertCompiles("idI104.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//./.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI105() {
        assertCompiles("idI105.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//./qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI106() {
        assertCompiles("idI106.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//./*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI107() {
        assertCompiles("idI107.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//./ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI108() {
        assertCompiles("idI108.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//qname/.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI109() {
        assertCompiles("idI109.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//qname1/qname2' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI110() {
        assertCompiles("idI110.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//qname/*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI111() {
        assertCompiles("idI111.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//qname/ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI112() {
        assertCompiles("idI112.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI113() {
        assertCompiles("idI113.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI114() {
        assertCompiles("idI114.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI115() {
        assertCompiles("idI115.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//*&#47;ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI116() {
        assertCompiles("idI116.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//ncname:*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI117() {
        assertCompiles("idI117.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//ncname:*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI118() {
        assertCompiles("idI118.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//ncname:*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI119() {
        assertCompiles("idI119.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='* | .//ncname1:*&#47;ncname2:*' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI120() {
        assertCompiles("idI120.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI121() {
        assertCompiles("idI121.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI122() {
        assertCompiles("idI122.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | *' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI123() {
        assertCompiles("idI123.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI124() {
        assertCompiles("idI124.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI125() {
        assertCompiles("idI125.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI126() {
        assertCompiles("idI126.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI127() {
        assertCompiles("idI127.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//ncname:*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI128() {
        assertCompiles("idI128.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//./.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI129() {
        assertCompiles("idI129.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//./qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI130() {
        assertCompiles("idI130.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//./*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI131() {
        assertCompiles("idI131.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//./ncname:*' , field contains
     * *
     */
    @Test
    @Tag("positive")
    public void idI132() {
        assertCompiles("idI132.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//qname/.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI133() {
        assertCompiles("idI133.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//qname1/qname2' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI134() {
        assertCompiles("idI134.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//qname/*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI135() {
        assertCompiles("idI135.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//qname/ncname:*' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI136() {
        assertCompiles("idI136.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//*&#47;.' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI137() {
        assertCompiles("idI137.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//*&#47;qname' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI138() {
        assertCompiles("idI138.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//*&#47;*' , field contains *
     */
    @Test
    @Tag("positive")
    public void idI139() {
        assertCompiles("idI139.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//*&#47;ncname:*' , field contains
     * *
     */
    @Test
    @Tag("positive")
    public void idI140() {
        assertCompiles("idI140.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//ncname:*&#47;.' , field contains
     * *
     */
    @Test
    @Tag("positive")
    public void idI141() {
        assertCompiles("idI141.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//ncname:*&#47;qname' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI142() {
        assertCompiles("idI142.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//ncname:*&#47;*' , field contains
     * *
     */
    @Test
    @Tag("positive")
    public void idI143() {
        assertCompiles("idI143.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='ncname1:* | .//ncname1:*&#47;ncname2:*' , field
     * contains *
     */
    @Test
    @Tag("positive")
    public void idI144() {
        assertCompiles("idI144.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='self::*' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI145() {
        assertCompilationFails("idI145.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='descendant-or-self::*' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI146() {
        assertCompilationFails("idI146.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='descendant::*' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI147() {
        assertCompilationFails("idI147.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='attribute::*' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI148() {
        assertCompilationFails("idI148.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='&#64;*' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI149() {
        assertCompilationFails("idI149.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='self::node()' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI150() {
        assertCompilationFails("idI150.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname[type="predicate"]' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI151() {
        assertCompilationFails("idI151.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector xpath='qname[predicate]' , field contains *
     */
    @Test
    @Tag("negative")
    public void idI152() {
        assertCompilationFails("idI152.xsd");
    }
}
