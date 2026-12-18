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
public class WildKTest extends MultiSchemaTestSupport {

    public WildKTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace =
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK001() throws Exception {
        checkSignature("wildK001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute
     */
    @Test
    @Tag("negative")
    public void wildK002() {
        assertCompilationFails("wildK002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK003() throws Exception {
        checkSignature("wildK003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK004() throws Exception {
        checkSignature("wildK004.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK005() throws Exception {
        checkSignature("wildK005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##target
     */
    @Test
    @Tag("negative")
    public void wildK006() {
        assertCompilationFails("wildK006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##all
     */
    @Test
    @Tag("negative")
    public void wildK007() {
        assertCompilationFails("wildK007.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = #anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK008() throws Exception {
        checkSignature("wildK008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = #local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK009() throws Exception {
        checkSignature("wildK009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = #other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK010() throws Exception {
        checkSignature("wildK010.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = #targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK011() throws Exception {
        checkSignature("wildK011.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = #target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK012() throws Exception {
        checkSignature("wildK012.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = #all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK013() throws Exception {
        checkSignature("wildK013.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK014() throws Exception {
        checkSignature("wildK014.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK015() throws Exception {
        checkSignature("wildK015.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK016() throws Exception {
        checkSignature("wildK016.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK017() throws Exception {
        checkSignature("wildK017.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK018() throws Exception {
        checkSignature("wildK018.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK019() throws Exception {
        checkSignature("wildK019.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other
     */
    @Test
    @Tag("negative")
    public void wildK020() {
        assertCompilationFails("wildK020.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##local
     */
    @Test
    @Tag("negative")
    public void wildK021() {
        assertCompilationFails("wildK021.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildK022() {
        assertCompilationFails("wildK022.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other ##local
     */
    @Test
    @Tag("negative")
    public void wildK023() {
        assertCompilationFails("wildK023.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildK024() {
        assertCompilationFails("wildK024.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local ##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK025() throws Exception {
        checkSignature("wildK025.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other ##local
     */
    @Test
    @Tag("negative")
    public void wildK026() {
        assertCompilationFails("wildK026.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildK027() {
        assertCompilationFails("wildK027.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##local ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildK028() {
        assertCompilationFails("wildK028.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##anyAttribute ##other ##local ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void wildK029() {
        assertCompilationFails("wildK029.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/1999/xhtml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK030() throws Exception {
        checkSignature("wildK030.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/1999/XSL/Transform
     * http://www.w3.org/1999/XML/xinclude
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK031() throws Exception {
        checkSignature("wildK031.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK032() throws Exception {
        checkSignature("wildK032.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/Graphics/SVG/
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK033() throws Exception {
        checkSignature("wildK033.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK034() throws Exception {
        checkSignature("wildK034.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/1999/XMLSchema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK035() throws Exception {
        checkSignature("wildK035.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/1999/XMLSchema
     * http://www.w3.org/1999/XMLSchema-instance http://www.w3.org/1999/XMLSchema-datatypes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK036() throws Exception {
        checkSignature("wildK036.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK037() throws Exception {
        checkSignature("wildK037.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##other http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("negative")
    public void wildK038() {
        assertCompilationFails("wildK038.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK039() throws Exception {
        checkSignature("wildK039.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##targetNamespace http://www.w3.org/1999/xhtml
     * http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude http://www.w3.org/1999/02/22-rdf-syntax-ns
     * http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/ http://www.w3.org/2000/02/xmldsig
     * http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK040() throws Exception {
        checkSignature("wildK040.xsd");
    }

    /**
     * TEST :Syntax Validation - any : anyAttribute with namespace = ##local ##targetNamespace
     * http://www.w3.org/1999/xhtml http://www.w3.org/1999/XSL/Transform http://www.w3.org/1999/XML/xinclude
     * http://www.w3.org/1999/02/22-rdf-syntax-ns http://www.w3.org/2000/01/rdf-schema http://www.w3.org/Graphics/SVG/
     * http://www.w3.org/2000/02/xmldsig http://www.w3.org/TR/2000/WD-xml-c14n-20000119
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildK041() throws Exception {
        checkSignature("wildK041.xsd");
    }
}
