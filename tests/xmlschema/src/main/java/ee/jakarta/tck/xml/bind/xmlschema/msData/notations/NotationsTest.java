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

package ee.jakarta.tck.xml.bind.xmlschema.msData.notations;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/notations/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cNotation_Declarations">cNotation_Declarations</a>
 */
public class NotationsTest extends MultiSchemaTestSupport {

    public NotationsTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.notations");
    }

    /**
     * TEST :Notations : Empty notation under schema
     */
    @Test
    @Tag("negative")
    public void notatA002() {
        assertCompilationFails("notatA002.xsd");
    }

    /**
     * TEST :Notations : Notation with ID="25"
     */
    @Test
    @Tag("negative")
    public void notatA005() {
        assertCompilationFails("notatA005.xsd");
    }

    /**
     * TEST :Notations : Notation with ID=""
     */
    @Test
    @Tag("negative")
    public void notatA006() {
        assertCompilationFails("notatA006.xsd");
    }

    /**
     * TEST :Notations : Duplicate ID="foo25" where foo25 is already exists
     */
    @Test
    @Tag("negative")
    public void notatA007() {
        assertCompilationFails("notatA007.xsd");
    }

    /**
     * TEST :Notations : Notation with name="foo"
     */
    @Test
    @Tag("negative")
    public void notatB001() {
        assertCompilationFails("notatB001.xsd");
    }

    /**
     * TEST :Notations : Declare a dupe Notation with the same name
     */
    @Test
    @Tag("negative")
    public void notatB005() {
        assertCompilationFails("notatB005.xsd");
    }

    /**
     * TEST :Notations : Name the Notation with an existing non-Notation name
     */
    @Test
    @Tag("positive")
    public void notatB006() {
        assertCompiles("notatB006.xsd");
    }

    /**
     * TEST :Notations : Notation with name="foo:bar"
     */
    @Test
    @Tag("negative")
    public void notatB008() {
        assertCompilationFails("notatB008.xsd");
    }

    /**
     * TEST :Notations : Notation with name=":bar"
     */
    @Test
    @Tag("negative")
    public void notatB009() {
        assertCompilationFails("notatB009.xsd");
    }

    /**
     * TEST :Notations : Notation with name="foo:"
     */
    @Test
    @Tag("negative")
    public void notatB010() {
        assertCompilationFails("notatB010.xsd");
    }

    /**
     * TEST :Notations : Notation with name=""
     */
    @Test
    @Tag("negative")
    public void notatB011() {
        assertCompilationFails("notatB011.xsd");
    }

    /**
     * TEST :Notations : Notation with name=" "
     */
    @Test
    @Tag("negative")
    public void notatB012() {
        assertCompilationFails("notatB012.xsd");
    }

    /**
     * TEST :Notations : Notation with name="-2.5foo"
     */
    @Test
    @Tag("negative")
    public void notatB013() {
        assertCompilationFails("notatB013.xsd");
    }

    /**
     * TEST :Notations : Notation with an attribute a:b="c" where a doesn't have a non-schema namespace
     */
    @Test
    @Tag("negative")
    public void notatE002() {
        assertCompilationFails("notatE002.xsd");
    }

    /**
     * TEST :Notations : Notation with an attribute foo="bar" where foo is a random attribute
     */
    @Test
    @Tag("negative")
    public void notatE003() {
        assertCompilationFails("notatE003.xsd");
    }

    /**
     * TEST :Notations : Notation appearing more than once under schema
     */
    @Test
    @Tag("positive")
    public void notatE004() {
        assertCompiles("notatE004.xsd");
    }

    /**
     * TEST :Notations : Notation with all as its parent
     */
    @Test
    @Tag("negative")
    public void notatF001() {
        assertCompilationFails("notatF001.xsd");
    }

    /**
     * TEST :Notations : Notation with all as its content
     */
    @Test
    @Tag("negative")
    public void notatF002() {
        assertCompilationFails("notatF002.xsd");
    }

    /**
     * TEST :Notations : Notation with annotation as its parent
     */
    @Test
    @Tag("negative")
    public void notatF003() {
        assertCompilationFails("notatF003.xsd");
    }

    /**
     * TEST :Notations : Notation with annotation as its content
     */
    @Test
    @Tag("positive")
    public void notatF004() {
        assertCompiles("notatF004.xsd");
    }

    /**
     * TEST :Notations : Notation with any as its parent
     */
    @Test
    @Tag("negative")
    public void notatF005() {
        assertCompilationFails("notatF005.xsd");
    }

    /**
     * TEST :Notations : Notation with any as its content
     */
    @Test
    @Tag("negative")
    public void notatF006() {
        assertCompilationFails("notatF006.xsd");
    }

    /**
     * TEST :Notations : Notation with anyAttribute as its parent
     */
    @Test
    @Tag("negative")
    public void notatF007() {
        assertCompilationFails("notatF007.xsd");
    }

    /**
     * TEST :Notations : Notation with anyAttribute as its content
     */
    @Test
    @Tag("negative")
    public void notatF008() {
        assertCompilationFails("notatF008.xsd");
    }

    /**
     * TEST :Notations : Notation with appInfo as its parent
     */
    @Test
    @Tag("positive")
    public void notatF009() {
        assertCompiles("notatF009.xsd");
    }

    /**
     * TEST :Notations : Notation with appInfo as its content
     */
    @Test
    @Tag("negative")
    public void notatF010() {
        assertCompilationFails("notatF010.xsd");
    }

    /**
     * TEST :Notations : Notation with attribute as its parent
     */
    @Test
    @Tag("negative")
    public void notatF011() {
        assertCompilationFails("notatF011.xsd");
    }

    /**
     * TEST :Notations : Notation with attribute as its content
     */
    @Test
    @Tag("negative")
    public void notatF012() {
        assertCompilationFails("notatF012.xsd");
    }

    /**
     * TEST :Notations : Notation with attributeGroup as its parent
     */
    @Test
    @Tag("negative")
    public void notatF013() {
        assertCompilationFails("notatF013.xsd");
    }

    /**
     * TEST :Notations : Notation with attributeGroup as its content
     */
    @Test
    @Tag("negative")
    public void notatF014() {
        assertCompilationFails("notatF014.xsd");
    }

    /**
     * TEST :Notations : Notation with choice as its parent
     */
    @Test
    @Tag("negative")
    public void notatF015() {
        assertCompilationFails("notatF015.xsd");
    }

    /**
     * TEST :Notations : Notation with choice as its content
     */
    @Test
    @Tag("negative")
    public void notatF016() {
        assertCompilationFails("notatF016.xsd");
    }

    /**
     * TEST :Notations : Notation with complexContent as its parent
     */
    @Test
    @Tag("negative")
    public void notatF017() {
        assertCompilationFails("notatF017.xsd");
    }

    /**
     * TEST :Notations : Notation with complexContent as its content
     */
    @Test
    @Tag("negative")
    public void notatF018() {
        assertCompilationFails("notatF018.xsd");
    }

    /**
     * TEST :Notations : Notation with complexType as its parent
     */
    @Test
    @Tag("negative")
    public void notatF019() {
        assertCompilationFails("notatF019.xsd");
    }

    /**
     * TEST :Notations : Notation with complexType as its content
     */
    @Test
    @Tag("negative")
    public void notatF020() {
        assertCompilationFails("notatF020.xsd");
    }

    /**
     * TEST :Notations : Notation with documentation as its parent
     */
    @Test
    @Tag("positive")
    public void notatF021() {
        assertCompiles("notatF021.xsd");
    }

    /**
     * TEST :Notations : Notation with documentation as its content
     */
    @Test
    @Tag("negative")
    public void notatF022() {
        assertCompilationFails("notatF022.xsd");
    }

    /**
     * TEST :Notations : Notation with element as its parent
     */
    @Test
    @Tag("negative")
    public void notatF023() {
        assertCompilationFails("notatF023.xsd");
    }

    /**
     * TEST :Notations : Notation with element as its content
     */
    @Test
    @Tag("negative")
    public void notatF024() {
        assertCompilationFails("notatF024.xsd");
    }

    /**
     * TEST :Notations : Notation with enumeration as its parent
     */
    @Test
    @Tag("negative")
    public void notatF025() {
        assertCompilationFails("notatF025.xsd");
    }

    /**
     * TEST :Notations : Notation with enumeration as its content
     */
    @Test
    @Tag("negative")
    public void notatF026() {
        assertCompilationFails("notatF026.xsd");
    }

    /**
     * TEST :Notations : Notation with extension as its parent
     */
    @Test
    @Tag("negative")
    public void notatF027() {
        assertCompilationFails("notatF027.xsd");
    }

    /**
     * TEST :Notations : Notation with extension as its content
     */
    @Test
    @Tag("negative")
    public void notatF028() {
        assertCompilationFails("notatF028.xsd");
    }

    /**
     * TEST :Notations : Notation with field as its parent
     */
    @Test
    @Tag("negative")
    public void notatF029() {
        assertCompilationFails("notatF029.xsd");
    }

    /**
     * TEST :Notations : Notation with field as its content
     */
    @Test
    @Tag("negative")
    public void notatF030() {
        assertCompilationFails("notatF030.xsd");
    }

    /**
     * TEST :Notations : Notation with group as its parent
     */
    @Test
    @Tag("negative")
    public void notatF031() {
        assertCompilationFails("notatF031.xsd");
    }

    /**
     * TEST :Notations : Notation with group as its content
     */
    @Test
    @Tag("negative")
    public void notatF032() {
        assertCompilationFails("notatF032.xsd");
    }

    /**
     * TEST :Notations : Notation with import as its parent
     */
    @Test
    @Tag("negative")
    public void notatF033() {
        assertCompilationFails("notatF033.xsd");
    }

    /**
     * TEST :Notations : Notation with import as its content
     */
    @Test
    @Tag("negative")
    public void notatF034() {
        assertCompilationFails("notatF034.xsd");
    }

    /**
     * TEST :Notations : Notation with include as its parent
     */
    @Test
    @Tag("negative")
    public void notatF035() {
        assertCompilationFails("notatF035.xsd");
    }

    /**
     * TEST :Notations : Notation with include as its content
     */
    @Test
    @Tag("negative")
    public void notatF036() {
        assertCompilationFails("notatF036.xsd");
    }

    /**
     * TEST :Notations : Notation with key as its parent
     */
    @Test
    @Tag("negative")
    public void notatF037() {
        assertCompilationFails("notatF037.xsd");
    }

    /**
     * TEST :Notations : Notation with key as its content
     */
    @Test
    @Tag("negative")
    public void notatF038() {
        assertCompilationFails("notatF038.xsd");
    }

    /**
     * TEST :Notations : Notation with keyRef as its parent
     */
    @Test
    @Tag("negative")
    public void notatF039() {
        assertCompilationFails("notatF039.xsd");
    }

    /**
     * TEST :Notations : Notation with keyRef as its content
     */
    @Test
    @Tag("negative")
    public void notatF040() {
        assertCompilationFails("notatF040.xsd");
    }

    /**
     * TEST :Notations : Notation with length as its parent
     */
    @Test
    @Tag("negative")
    public void notatF041() {
        assertCompilationFails("notatF041.xsd");
    }

    /**
     * TEST :Notations : Notation with length as its content
     */
    @Test
    @Tag("negative")
    public void notatF042() {
        assertCompilationFails("notatF042.xsd");
    }

    /**
     * TEST :Notations : Notation with list as its parent
     */
    @Test
    @Tag("negative")
    public void notatF043() {
        assertCompilationFails("notatF043.xsd");
    }

    /**
     * TEST :Notations : Notation with list as its content
     */
    @Test
    @Tag("negative")
    public void notatF044() {
        assertCompilationFails("notatF044.xsd");
    }

    /**
     * TEST :Notations : Notation with maxInclusive as its parent
     */
    @Test
    @Tag("negative")
    public void notatF045() {
        assertCompilationFails("notatF045.xsd");
    }

    /**
     * TEST :Notations : Notation with maxInclusive as its content
     */
    @Test
    @Tag("negative")
    public void notatF046() {
        assertCompilationFails("notatF046.xsd");
    }

    /**
     * TEST :Notations : Notation with maxLength as its parent
     */
    @Test
    @Tag("negative")
    public void notatF047() {
        assertCompilationFails("notatF047.xsd");
    }

    /**
     * TEST :Notations : Notation with maxLength as its content
     */
    @Test
    @Tag("negative")
    public void notatF048() {
        assertCompilationFails("notatF048.xsd");
    }

    /**
     * TEST :Notations : Notation with minInclusive as its parent
     */
    @Test
    @Tag("negative")
    public void notatF049() {
        assertCompilationFails("notatF049.xsd");
    }

    /**
     * TEST :Notations : Notation with minInclusive as its content
     */
    @Test
    @Tag("negative")
    public void notatF050() {
        assertCompilationFails("notatF050.xsd");
    }

    /**
     * TEST :Notations : Notation with minLength as its parent
     */
    @Test
    @Tag("negative")
    public void notatF051() {
        assertCompilationFails("notatF051.xsd");
    }

    /**
     * TEST :Notations : Notation with minLength as its content
     */
    @Test
    @Tag("negative")
    public void notatF052() {
        assertCompilationFails("notatF052.xsd");
    }

    /**
     * TEST :Notations : Notation with pattern as its parent
     */
    @Test
    @Tag("negative")
    public void notatF053() {
        assertCompilationFails("notatF053.xsd");
    }

    /**
     * TEST :Notations : Notation with pattern as its content
     */
    @Test
    @Tag("negative")
    public void notatF054() {
        assertCompilationFails("notatF054.xsd");
    }

    /**
     * TEST :Notations : Notation with redefine as its parent
     */
    @Test
    @Tag("negative")
    public void notatF055() {
        assertCompilationFails("notatF055.xsd");
    }

    /**
     * TEST :Notations : Notation with redefine as its content
     */
    @Test
    @Tag("negative")
    public void notatF056() {
        assertCompilationFails("notatF056.xsd");
    }

    /**
     * TEST :Notations : Notation with restriction as its parent
     */
    @Test
    @Tag("negative")
    public void notatF057() {
        assertCompilationFails("notatF057.xsd");
    }

    /**
     * TEST :Notations : Notation with restriction as its content
     */
    @Test
    @Tag("negative")
    public void notatF058() {
        assertCompilationFails("notatF058.xsd");
    }

    /**
     * TEST :Notations : Notation with schema as its content
     */
    @Test
    @Tag("negative")
    public void notatF060() {
        assertCompilationFails("notatF060.xsd");
    }

    /**
     * TEST :Notations : Notation with selector as its parent
     */
    @Test
    @Tag("negative")
    public void notatF061() {
        assertCompilationFails("notatF061.xsd");
    }

    /**
     * TEST :Notations : Notation with selector as its content
     */
    @Test
    @Tag("negative")
    public void notatF062() {
        assertCompilationFails("notatF062.xsd");
    }

    /**
     * TEST :Notations : Notation with sequence as its parent
     */
    @Test
    @Tag("negative")
    public void notatF063() {
        assertCompilationFails("notatF063.xsd");
    }

    /**
     * TEST :Notations : Notation with sequence as its content
     */
    @Test
    @Tag("negative")
    public void notatF064() {
        assertCompilationFails("notatF064.xsd");
    }

    /**
     * TEST :Notations : Notation with simpleContent as its parent
     */
    @Test
    @Tag("negative")
    public void notatF065() {
        assertCompilationFails("notatF065.xsd");
    }

    /**
     * TEST :Notations : Notation with simpleContent as its content
     */
    @Test
    @Tag("negative")
    public void notatF066() {
        assertCompilationFails("notatF066.xsd");
    }

    /**
     * TEST :Notations : Notation with simpleType as its parent
     */
    @Test
    @Tag("negative")
    public void notatF067() {
        assertCompilationFails("notatF067.xsd");
    }

    /**
     * TEST :Notations : Notation with simpleType as its content
     */
    @Test
    @Tag("negative")
    public void notatF068() {
        assertCompilationFails("notatF068.xsd");
    }

    /**
     * TEST :Notations : Notation with union as its parent
     */
    @Test
    @Tag("negative")
    public void notatF069() {
        assertCompilationFails("notatF069.xsd");
    }

    /**
     * TEST :Notations : Notation with union as its content
     */
    @Test
    @Tag("negative")
    public void notatF070() {
        assertCompilationFails("notatF070.xsd");
    }

    /**
     * TEST :Notations : Notation with unique as its parent
     */
    @Test
    @Tag("negative")
    public void notatF071() {
        assertCompilationFails("notatF071.xsd");
    }

    /**
     * TEST :Notations : Notation with unique as its content
     */
    @Test
    @Tag("negative")
    public void notatF072() {
        assertCompilationFails("notatF072.xsd");
    }

    /**
     * TEST :Notations : Notation with some text as its content
     */
    @Test
    @Tag("negative")
    public void notatG001() {
        assertCompilationFails("notatG001.xsd");
    }

    /**
     * TEST :Notations : Notation with some well formed XML
     */
    @Test
    @Tag("negative")
    public void notatG002() {
        assertCompilationFails("notatG002.xsd");
    }

    /**
     * TEST :Notations : Notation with known entities &amp; " '
     */
    @Test
    @Tag("negative")
    public void notatG003() {
        assertCompilationFails("notatG003.xsd");
    }

    /**
     * TEST :Notations : Schema with 3 three Notations and an attribute with type=NOTATION
     */
    @Test
    @Tag("negative")
    public void notatG006() {
        assertCompilationFails("notatG006.xsd");
    }
}
