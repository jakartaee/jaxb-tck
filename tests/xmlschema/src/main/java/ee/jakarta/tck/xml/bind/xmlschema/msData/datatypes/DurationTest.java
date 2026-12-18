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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/jaxb}.
 */
public class DurationTest extends MultiSchemaTestSupport {

    public DurationTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration001_1969() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=P1Y2M3DT10H30M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration002_1970() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration002_1970.v
     */
    @Test
    @Tag("positive")
    public void duration002_1970_document() throws Exception {
        validDocument("duration.xsd", "duration002.xml", "duration002_1970-duration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration002_1970_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P1347Y
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration003_1971() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration003_1971.v
     */
    @Test
    @Tag("positive")
    public void duration003_1971_document() throws Exception {
        validDocument("duration.xsd", "duration003.xml", "duration003_1971-duration003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration003_1971_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P1347M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration004_1972() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration004_1972.v
     */
    @Test
    @Tag("positive")
    public void duration004_1972_document() throws Exception {
        validDocument("duration.xsd", "duration004.xml", "duration004_1972-duration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration004_1972_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration005_1973() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration005_1973.v
     */
    @Test
    @Tag("positive")
    public void duration005_1973_document() throws Exception {
        validDocument("duration.xsd", "duration005.xml", "duration005_1973-duration005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration005_1973_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P0Y1347M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration006_1974() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration006_1974.v
     */
    @Test
    @Tag("positive")
    public void duration006_1974_document() throws Exception {
        validDocument("duration.xsd", "duration006.xml", "duration006_1974-duration006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration006_1974_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P0Y1347M0D
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration007_1975() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration007_1975.v
     */
    @Test
    @Tag("positive")
    public void duration007_1975_document() throws Exception {
        validDocument("duration.xsd", "duration007.xml", "duration007_1975-duration007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration007_1975_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P-1347M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration008_1976() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-P1347M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration009_1977() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration009_1977.v
     */
    @Test
    @Tag("positive")
    public void duration009_1977_document() throws Exception {
        validDocument("duration.xsd", "duration009.xml", "duration009_1977-duration009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration009_1977_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P1Y2MT
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration010_1978() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=P200.5Y
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration011_1979() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=PT2153.5S
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration012_1980() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration012_1980.v
     */
    @Test
    @Tag("positive")
    public void duration012_1980_document() throws Exception {
        validDocument("duration.xsd", "duration012.xml", "duration012_1980-duration012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration012_1980_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration012.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1234Y
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration013_1981() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=P0Y0M3D
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration014_1982() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration014_1982.v
     */
    @Test
    @Tag("positive")
    public void duration014_1982_document() throws Exception {
        validDocument("duration.xsd", "duration014.xml", "duration014_1982-duration014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration014_1982_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration014.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=T312H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration015_1983() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=PT31H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration016_1984() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration016_1984.v
     */
    @Test
    @Tag("positive")
    public void duration016_1984_document() throws Exception {
        validDocument("duration.xsd", "duration016.xml", "duration016_1984-duration016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration016_1984_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration016.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=PT31M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration017_1985() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration017_1985.v
     */
    @Test
    @Tag("positive")
    public void duration017_1985_document() throws Exception {
        validDocument("duration.xsd", "duration017.xml", "duration017_1985-duration017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration017_1985_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration017.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=PT31S
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration018_1986() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration018_1986.v
     */
    @Test
    @Tag("positive")
    public void duration018_1986_document() throws Exception {
        validDocument("duration.xsd", "duration018.xml", "duration018_1986-duration018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration018_1986_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration018.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P0Y0M0D
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration019_1987() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration019_1987.v
     */
    @Test
    @Tag("positive")
    public void duration019_1987_document() throws Exception {
        validDocument("duration.xsd", "duration019.xml", "duration019_1987-duration019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration019_1987_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration019.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P0Y0M0DT0H0M0.0001S
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration020_1988() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration020_1988.v
     */
    @Test
    @Tag("positive")
    public void duration020_1988_document() throws Exception {
        validDocument("duration.xsd", "duration020.xml", "duration020_1988-duration020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration020_1988_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration020.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P0Y0M0DT0H-0M0.0001S
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration021_1989() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=P1Y13M15DT12H30M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration022_1990() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration022_1990.v
     */
    @Test
    @Tag("positive")
    public void duration022_1990_document() throws Exception {
        validDocument("duration.xsd", "duration022.xml", "duration022_1990-duration022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration022_1990_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration022.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P1Y2M32DT12H30M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration023_1991() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration023_1991.v
     */
    @Test
    @Tag("positive")
    public void duration023_1991_document() throws Exception {
        validDocument("duration.xsd", "duration023.xml", "duration023_1991-duration023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration023_1991_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration023.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P1Y2M15DT25H30M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration024_1992() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration024_1992.v
     */
    @Test
    @Tag("positive")
    public void duration024_1992_document() throws Exception {
        validDocument("duration.xsd", "duration024.xml", "duration024_1992-duration024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration024_1992_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration024.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P1Y2M15DT11H60M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration025_1993() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration025_1993.v
     */
    @Test
    @Tag("positive")
    public void duration025_1993_document() throws Exception {
        validDocument("duration.xsd", "duration025.xml", "duration025_1993-duration025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration025_1993_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration025.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=P2000Y2M29DT10H30M
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration026_1994() throws Exception {
        checkSignature("duration.xsd");
    }

    /**
     * Legacy test case: duration026_1994.v
     */
    @Test
    @Tag("positive")
    public void duration026_1994_document() throws Exception {
        validDocument("duration.xsd", "duration026.xml", "duration026_1994-duration026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration026_1994_validationCheck() throws Exception {
        validationCheck("duration.xsd", "duration026.xml");
    }

    /**
     * TEST :Facet Schemas for string : Test for simpleType of duration
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration027_1995() throws Exception {
        checkSignature("duration027.xsd");
    }

    /**
     * Legacy test case: duration027_1995.v
     */
    @Test
    @Tag("positive")
    public void duration027_1995_document() throws Exception {
        validDocument("duration027.xsd", "duration027.xml", "duration027_1995-duration027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration027_1995_validationCheck() throws Exception {
        validationCheck("duration027.xsd", "duration027.xml");
    }

    /**
     * TEST :Facet Schemas for string : string 'P' for duration should raise error
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration028_1996() throws Exception {
        checkSignature("datatypes.xsd");
    }

    /**
     * TEST :Facet Schemas for string : For duration, the designator 'T' shall be absent if all of the time items are
     * absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration029_1997() throws Exception {
        checkSignature("datatypes.xsd");
    }

    /**
     * TEST :Facet Schemas for string : For duration, the number and its corresponding designator better be pair
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration030_1998() throws Exception {
        checkSignature("datatypes.xsd");
    }
}
