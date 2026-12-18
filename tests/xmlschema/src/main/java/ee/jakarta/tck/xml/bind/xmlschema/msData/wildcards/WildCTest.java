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

package ee.jakarta.tck.xml.bind.xmlschema.msData.wildcards;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/wildcards/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Wildcards">Wildcards</a>
 */
public class WildCTest extends MultiSchemaTestSupport {

    public WildCTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace =
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC030() throws Exception {
        checkSignature("wildC030.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC031() throws Exception {
        checkSignature("wildC031.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC032() throws Exception {
        checkSignature("wildC032.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC033() throws Exception {
        checkSignature("wildC033.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC034() throws Exception {
        checkSignature("wildC034.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##target
     */
    @Test
    @Tag("negative")
    public void wildC035() {
        assertCompilationFails("wildC035.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##all
     */
    @Test
    @Tag("negative")
    public void wildC036() {
        assertCompilationFails("wildC036.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = #any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC037() throws Exception {
        checkSignature("wildC037.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = #local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC038() throws Exception {
        checkSignature("wildC038.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = #other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC039() throws Exception {
        checkSignature("wildC039.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = #targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC040() throws Exception {
        checkSignature("wildC040.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = #target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC041() throws Exception {
        checkSignature("wildC041.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = #all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC042() throws Exception {
        checkSignature("wildC042.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC043() throws Exception {
        checkSignature("wildC043.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC044() throws Exception {
        checkSignature("wildC044.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC045() throws Exception {
        checkSignature("wildC045.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC046() throws Exception {
        checkSignature("wildC046.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC047() throws Exception {
        checkSignature("wildC047.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC048() throws Exception {
        checkSignature("wildC048.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other
     */
    @Test
    @Tag("negative")
    public void wildC049() {
        assertCompilationFails("wildC049.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##local
     */
    @Test
    @Tag("negative")
    public void wildC050() {
        assertCompilationFails("wildC050.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildC051() {
        assertCompilationFails("wildC051.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other ##local
     */
    @Test
    @Tag("negative")
    public void wildC052() {
        assertCompilationFails("wildC052.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildC053() {
        assertCompilationFails("wildC053.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local ##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC054() throws Exception {
        checkSignature("wildC054.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other ##local
     */
    @Test
    @Tag("negative")
    public void wildC055() {
        assertCompilationFails("wildC055.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildC056() {
        assertCompilationFails("wildC056.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##local ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildC057() {
        assertCompilationFails("wildC057.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any ##other ##local ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildC058() {
        assertCompilationFails("wildC058.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://www.w3.org/1999/xhtml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC059() throws Exception {
        checkSignature("wildC059.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://www.w3.org/1999/XSL/Transform
     * http://www.w3.org/1999/XML/xinclude
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC060() throws Exception {
        checkSignature("wildC060.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC061() throws Exception {
        checkSignature("wildC061.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://www.w3.org/Graphics/SVG/
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC062() throws Exception {
        checkSignature("wildC062.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC063() throws Exception {
        checkSignature("wildC063.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://www.w3.org/1999/XMLSchema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC064() throws Exception {
        checkSignature("wildC064.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = http://www.w3.org/1999/XMLSchema
     * http://www.w3.org/1999/XMLSchema-instance http://www.w3.org/1999/XMLSchema-datatypes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC065() throws Exception {
        checkSignature("wildC065.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##any http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("negative")
    public void wildC066() {
        assertCompilationFails("wildC066.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##other http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("negative")
    public void wildC067() {
        assertCompilationFails("wildC067.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC068() throws Exception {
        checkSignature("wildC068.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##targetNamespace http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC069() throws Exception {
        checkSignature("wildC069.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with namespace = ##local ##targetNamespace http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildC070() throws Exception {
        checkSignature("wildC070.xsd");
    }
}
