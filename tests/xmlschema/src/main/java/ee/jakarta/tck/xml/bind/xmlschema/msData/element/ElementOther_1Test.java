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

package ee.jakarta.tck.xml.bind.xmlschema.msData.element;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/element/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cElement_Declarations">cElement_Declarations</a>
 */
public class ElementOther_1Test extends MultiSchemaTestSupport {

    public ElementOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Empty Element
     */
    @Test
    @Tag("negative")
    public void elemA001() {
        assertCompilationFails("elemA001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='foo'
     */
    @Test
    @Tag("positive")
    public void elemA002() {
        assertCompiles("elemA002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='_foo'
     */
    @Test
    @Tag("positive")
    public void elemA003() {
        assertCompiles("elemA003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='name'
     */
    @Test
    @Tag("positive")
    public void elemA004() {
        assertCompiles("elemA004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='_foo-2.5??'
     */
    @Test
    @Tag("positive")
    public void elemA005() {
        assertCompiles("elemA005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Declare a dupe element with the same name
     */
    @Test
    @Tag("negative")
    public void elemA006() {
        assertCompilationFails("elemA006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Name the element with an existing
     * non-element name
     */
    @Test
    @Tag("positive")
    public void elemA007() {
        assertCompiles("elemA007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='foo:bar'
     */
    @Test
    @Tag("negative")
    public void elemA009() {
        assertCompilationFails("elemA009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name=':bar'
     */
    @Test
    @Tag("negative")
    public void elemA010() {
        assertCompilationFails("elemA010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='foo:'
     */
    @Test
    @Tag("negative")
    public void elemA011() {
        assertCompilationFails("elemA011.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name=''
     */
    @Test
    @Tag("negative")
    public void elemA012() {
        assertCompilationFails("elemA012.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name=' '
     */
    @Test
    @Tag("negative")
    public void elemA013() {
        assertCompilationFails("elemA013.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='-2.5foo'
     */
    @Test
    @Tag("negative")
    public void elemA014() {
        assertCompilationFails("elemA014.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='xml'
     */
    @Test
    @Tag("positive")
    public void elemA015() {
        assertCompiles("elemA015.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='xmlns'
     */
    @Test
    @Tag("positive")
    public void elemA016() {
        assertCompiles("elemA016.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with name='xsd'
     */
    @Test
    @Tag("positive")
    public void elemA017() {
        assertCompiles("elemA017.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='true'
     */
    @Test
    @Tag("positive")
    public void elemB001() {
        assertCompiles("elemB001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='false'
     */
    @Test
    @Tag("positive")
    public void elemB002() {
        assertCompiles("elemB002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='True'
     */
    @Test
    @Tag("negative")
    public void elemB003() {
        assertCompilationFails("elemB003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='False'
     */
    @Test
    @Tag("negative")
    public void elemB004() {
        assertCompilationFails("elemB004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract=''
     */
    @Test
    @Tag("negative")
    public void elemB005() {
        assertCompilationFails("elemB005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='boolean'
     */
    @Test
    @Tag("negative")
    public void elemB006() {
        assertCompilationFails("elemB006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='1'
     */
    @Test
    @Tag("positive")
    public void elemB007() {
        assertCompiles("elemB007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='0'
     */
    @Test
    @Tag("positive")
    public void elemB008() {
        assertCompiles("elemB008.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='abstract'
     */
    @Test
    @Tag("negative")
    public void elemB009() {
        assertCompilationFails("elemB009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with abstract='true false'
     */
    @Test
    @Tag("negative")
    public void elemB010() {
        assertCompilationFails("elemB010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='#all'
     */
    @Test
    @Tag("positive")
    public void elemC001() {
        assertCompiles("elemC001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='extension'
     */
    @Test
    @Tag("positive")
    public void elemC002() {
        assertCompiles("elemC002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='restriction'
     */
    @Test
    @Tag("positive")
    public void elemC003() {
        assertCompiles("elemC003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='substitution'
     */
    @Test
    @Tag("positive")
    public void elemC004() {
        assertCompiles("elemC004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='extension
     * restriction'
     */
    @Test
    @Tag("positive")
    public void elemC005() {
        assertCompiles("elemC005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='restriction
     * substitution'
     */
    @Test
    @Tag("positive")
    public void elemC006() {
        assertCompiles("elemC006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='substitution
     * extension'
     */
    @Test
    @Tag("positive")
    public void elemC007() {
        assertCompiles("elemC007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='extension restriction
     * substitution'
     */
    @Test
    @Tag("positive")
    public void elemC008() {
        assertCompiles("elemC008.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='foo'
     */
    @Test
    @Tag("negative")
    public void elemC009() {
        assertCompilationFails("elemC009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='#All'
     */
    @Test
    @Tag("negative")
    public void elemC010() {
        assertCompilationFails("elemC010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='Extension'
     */
    @Test
    @Tag("negative")
    public void elemC011() {
        assertCompilationFails("elemC011.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='Restriction'
     */
    @Test
    @Tag("negative")
    public void elemC012() {
        assertCompilationFails("elemC012.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='Subsitution'
     */
    @Test
    @Tag("negative")
    public void elemC013() {
        assertCompilationFails("elemC013.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='#all extension
     * restriction substitution'
     */
    @Test
    @Tag("negative")
    public void elemC014() {
        assertCompilationFails("elemC014.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='extension foo'
     */
    @Test
    @Tag("negative")
    public void elemC015() {
        assertCompilationFails("elemC015.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='restriction foo'
     */
    @Test
    @Tag("negative")
    public void elemC016() {
        assertCompilationFails("elemC016.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block='substitution foo'
     */
    @Test
    @Tag("negative")
    public void elemC017() {
        assertCompilationFails("elemC017.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block=''
     */
    @Test
    @Tag("positive")
    public void elemC018() {
        assertCompiles("elemC018.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Clash with final="extension" and
     * block="extension"
     */
    @Test
    @Tag("positive")
    public void elemC020() {
        assertCompiles("elemC020.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with default='foo' and the
     * content is textOnly
     */
    @Test
    @Tag("positive")
    public void elemD001() {
        assertCompiles("elemD001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with default='foo' and the
     * content is simpleType
     */
    @Test
    @Tag("positive")
    public void elemD002() {
        assertCompiles("elemD002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Clash with fixed="foo" and default="foo"
     */
    @Test
    @Tag("negative")
    public void elemD003() {
        assertCompilationFails("elemD003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type is complexType and default
     * is present
     */
    @Test
    @Tag("negative")
    public void elemD004() {
        assertCompilationFails("elemD004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with default='foo' and the
     * content is not a textOnly
     */
    @Test
    @Tag("negative")
    public void elemD005() {
        assertCompilationFails("elemD005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with default=''
     */
    @Test
    @Tag("positive")
    public void elemD006() {
        assertCompiles("elemD006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with substitutionGroup='foo'
     * where foo is a pre-defined element
     */
    @Test
    @Tag("positive")
    public void elemE001() {
        assertCompiles("elemE001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with
     * substitutionGroup='substitutionGroup'
     */
    @Test
    @Tag("positive")
    public void elemE002() {
        assertCompiles("elemE002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with substitutionGroup='_foo'
     */
    @Test
    @Tag("positive")
    public void elemE003() {
        assertCompiles("elemE003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with
     * substitutionGroup='_foo-2.5??'
     */
    @Test
    @Tag("positive")
    public void elemE004() {
        assertCompiles("elemE004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with substitutionGroup='foo'
     * where foo is derived from simpleType
     */
    @Test
    @Tag("positive")
    public void elemE005() {
        assertCompiles("elemE005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with substitutionGroup='-foo'
     */
    @Test
    @Tag("negative")
    public void elemE006() {
        assertCompilationFails("elemE006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with substitutionGroup=''
     */
    @Test
    @Tag("negative")
    public void elemE007() {
        assertCompilationFails("elemE007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with substitutionGroup='foo'
     * where element foo doesn't exist
     */
    @Test
    @Tag("negative")
    public void elemE008() {
        assertCompilationFails("elemE008.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with substitutionGroup='foo'
     * where foo directly pointing to a simpleType
     */
    @Test
    @Tag("negative")
    public void elemE009() {
        assertCompilationFails("elemE009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='#all'
     */
    @Test
    @Tag("positive")
    public void elemF001() {
        assertCompiles("elemF001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='extension'
     */
    @Test
    @Tag("positive")
    public void elemF002() {
        assertCompiles("elemF002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='restriction'
     */
    @Test
    @Tag("positive")
    public void elemF003() {
        assertCompiles("elemF003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='substitution'
     */
    @Test
    @Tag("negative")
    public void elemF004() {
        assertCompilationFails("elemF004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='extension
     * restriction'
     */
    @Test
    @Tag("positive")
    public void elemF005() {
        assertCompiles("elemF005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='restriction
     * substitution'
     */
    @Test
    @Tag("negative")
    public void elemF006() {
        assertCompilationFails("elemF006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='substitution
     * extension'
     */
    @Test
    @Tag("negative")
    public void elemF007() {
        assertCompilationFails("elemF007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='extension restriction
     * substitution'
     */
    @Test
    @Tag("negative")
    public void elemF008() {
        assertCompilationFails("elemF008.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='foo'
     */
    @Test
    @Tag("negative")
    public void elemF009() {
        assertCompilationFails("elemF009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='#All'
     */
    @Test
    @Tag("negative")
    public void elemF010() {
        assertCompilationFails("elemF010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='Extension'
     */
    @Test
    @Tag("negative")
    public void elemF011() {
        assertCompilationFails("elemF011.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='Restriction'
     */
    @Test
    @Tag("negative")
    public void elemF012() {
        assertCompilationFails("elemF012.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='Subsitution'
     */
    @Test
    @Tag("negative")
    public void elemF013() {
        assertCompilationFails("elemF013.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='#all extension
     * restriction substitution'
     */
    @Test
    @Tag("negative")
    public void elemF014() {
        assertCompilationFails("elemF014.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='extension foo'
     */
    @Test
    @Tag("negative")
    public void elemF015() {
        assertCompilationFails("elemF015.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='restriction foo'
     */
    @Test
    @Tag("negative")
    public void elemF016() {
        assertCompilationFails("elemF016.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='substitution foo'
     */
    @Test
    @Tag("negative")
    public void elemF017() {
        assertCompilationFails("elemF017.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final=''
     */
    @Test
    @Tag("positive")
    public void elemF018() {
        assertCompiles("elemF018.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with fixed='foo' and the content
     * is textOnly
     */
    @Test
    @Tag("positive")
    public void elemG001() {
        assertCompiles("elemG001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with fixed='foo' and the content
     * is simpleType
     */
    @Test
    @Tag("positive")
    public void elemG002() {
        assertCompiles("elemG002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type is complexType and fixed is
     * present
     */
    @Test
    @Tag("negative")
    public void elemG003() {
        assertCompilationFails("elemG003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with fixed='foo' and the content
     * is not a textOnly
     */
    @Test
    @Tag("negative")
    public void elemG004() {
        assertCompilationFails("elemG004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with fixed=''
     */
    @Test
    @Tag("positive")
    public void elemG005() {
        assertCompiles("elemG005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with its schema
     * elementFormDefault='qualified'
     */
    @Test
    @Tag("positive")
    public void elemH001() {
        assertCompiles("elemH001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with its schema
     * elementFormDefault='unqualified'
     */
    @Test
    @Tag("positive")
    public void elemH002() {
        assertCompiles("elemH002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with its schema
     * elementFormDefault=''
     */
    @Test
    @Tag("negative")
    public void elemH003() {
        assertCompilationFails("elemH003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with its schema
     * elementFormDefault='Qualified'
     */
    @Test
    @Tag("negative")
    public void elemH004() {
        assertCompilationFails("elemH004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with its schema
     * elementFormDefault='Unqualified'
     */
    @Test
    @Tag("negative")
    public void elemH005() {
        assertCompilationFails("elemH005.xsd");
    }
}
