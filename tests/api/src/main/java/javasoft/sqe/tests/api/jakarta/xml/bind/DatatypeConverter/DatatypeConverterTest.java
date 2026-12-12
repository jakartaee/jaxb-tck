/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package javasoft.sqe.tests.api.jakarta.xml.bind.DatatypeConverter;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.TimeZone;
import javax.xml.XMLConstants;
import jakarta.xml.bind.DatatypeConverterInterface;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.DatatypeConverter;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import java.io.StringReader;
import java.io.PrintWriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Provides DatatypeConverter tests.
 *
 * DatatypeConverter tests. Conversion tests are done while unmarshalling
 * xml data.
 *
 * <p>Tested class: {@code jakarta.xml.bind.DatatypeConverter}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/DatatypeConverter/DatatypeConverter.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DatatypeConverterTest {

    /** Output of the test (was the JavaTest "ref" writer). */
    private final PrintWriter ref = new PrintWriter(System.out, true);

    private static NamespaceContext xsdNamespaceContext = new NamespaceContext(){

        public String getNamespaceURI(String prefix) {
            if("xsd".equals(prefix)){
                return XMLConstants.W3C_XML_SCHEMA_NS_URI;
            }
            return null;
        }

        public String getPrefix(String namespaceURI) {
            if(XMLConstants.W3C_XML_SCHEMA_NS_URI.equals(namespaceURI)){
                return "xsd";
            }
            return null;
        }

        public Iterator getPrefixes(String namespaceURI) {
            return Collections.singleton("xsd").iterator();
        }

    }; 


    public void test(DatatypeConverterTestDriver.Test test){
        String document = 
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \n"+
        "<jck:root xmlns:jck=\"jck-jaxb-test/DatatypeConverter\"\n"+ 
        "          xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n"+ 
        "          xsi:schemaLocation=\"jck-jaxb-test/DatatypeConverter DatatypeConverter.xsd \">\n"+
        "    <child>test</child>\n"+
        "</jck:root>";
        JAXBContext context;
        try {
            context = JAXBContext.newInstance(Root.class);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create an instance of JAXBContext: "+e, e);
        }
        Unmarshaller unmarshaller; 
        try {
            unmarshaller = context.createUnmarshaller();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create unmarshaller: "+e, e);
        }
        DatatypeConverterTestDriver.init(test);
        try {
            unmarshaller.unmarshal(new StringReader(document));
        } catch (JAXBException e) {
            throw new AssertionFailedError("Error on unmarshalling: "+e, e);
        }
        DatatypeConverterTestDriver.verify();
    }


    /**
     * parseString
     *
     * Tests parseString method.
     *
     * <p>Assertion: parseString method test.
     *
     * <p>Tested member: {@code public static java.lang.String parseString(java.lang.String lexicalXSDString)}
     *
     * <p>Legacy test case: parseString001
     */
    @Test
    public void parseString001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "string";
                String parsed = DatatypeConverter.parseString(str);
                if(!str.equals(parsed)){
                    throw new AssertionFailedError("\""+str+"\" --> \""+parsed+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseInteger
     *
     * Tests parseInteger method.
     *
     * <p>Assertion: parseInteger method test.
     *
     * <p>Tested member: {@code public static java.math.BigInteger parseInteger(java.lang.String lexicalXSDInteger)}
     *
     * <p>Legacy test case: parseInteger001
     */
    @Test
    public void parseInteger001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " +238 ";
                BigInteger bigI = DatatypeConverter.parseInteger(str);
                if(!bigI.equals(new BigInteger("238"))){
                    throw new AssertionFailedError("\""+str+"\" --> \""+bigI+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseInt
     *
     * Tests parseInt001 method.
     *
     * <p>Assertion: parseInt method test.
     *
     * <p>Tested member: {@code public static int parseInt(java.lang.String lexicalXSDInt)}
     *
     * <p>Legacy test case: parseInt001
     */
    @Test
    public void parseInt001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " +238 ";
                int i = DatatypeConverter.parseInt(str);
                if(i != 238){
                    throw new AssertionFailedError("\""+str+"\" --> \""+i+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseLong
     *
     * Tests parseLong method.
     *
     * <p>Assertion: parseLong method test.
     *
     * <p>Tested member: {@code public static long parseLong(java.lang.String lexicalXSDLong)}
     *
     * <p>Legacy test case: parseLong001
     */
    @Test
    public void parseLong001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " +238 ";
                long l = DatatypeConverter.parseLong(str);
                if(l != 238L){
                    throw new AssertionFailedError("\""+str+"\" --> \""+l+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseShort
     *
     * Tests parseShort method.
     *
     * <p>Assertion: parseShort method test.
     *
     * <p>Tested member: {@code public static short parseShort(java.lang.String lexicalXSDShort)}
     *
     * <p>Legacy test case: parseShort001
     */
    @Test
    public void parseShort001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " +32767 ";
                short s = DatatypeConverter.parseShort(str);
                if(s != 32767){
                    throw new AssertionFailedError("\""+str+"\" --> \""+s+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseDecimal
     *
     * Tests parseDecimal method.
     *
     * <p>Assertion: parseDecimal method test.
     *
     * <p>Tested member: {@code public static java.math.BigDecimal parseDecimal(java.lang.String lexicalXSDDecimal)}
     *
     * <p>Legacy test case: parseDecimal001
     */
    @Test
    public void parseDecimal001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " +12678967.543233 ";
                BigDecimal bigD = DatatypeConverter.parseDecimal(str);
                if(!bigD.equals(new BigDecimal("12678967.543233"))){
                    throw new AssertionFailedError("\""+str+"\" --> \""+bigD+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseFloat
     *
     * Tests parseFloat001 method.
     *
     * <p>Assertion: parseFloat method test.
     *
     * <p>Tested member: {@code public static float parseFloat(java.lang.String lexicalXSDFloat)}
     *
     * <p>Legacy test case: parseFloat001
     */
    @Test
    public void parseFloat001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " 1.278e-2 ";
                float f = DatatypeConverter.parseFloat(str);
                if(Math.abs(f-0.01278f)>0.0000001f){
                    throw new AssertionFailedError("\""+str+"\" --> \""+f+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseDouble
     *
     * Tests parseDouble method.
     *
     * <p>Assertion: parseDouble method test.
     *
     * <p>Tested member: {@code public static double parseDouble(java.lang.String lexicalXSDDouble)}
     *
     * <p>Legacy test case: parseDouble001
     */
    @Test
    public void parseDouble001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " 1.278e-2 ";
                double d = DatatypeConverter.parseDouble(str);
                if(Math.abs(d-0.01278)>0.0000001f){
                    throw new AssertionFailedError("\""+str+"\" --> \""+d+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseBoolean
     *
     * Tests parseBoolean method.
     *
     * <p>Assertion: parseBoolean method test.
     *
     * <p>Tested member: {@code public static boolean parseBoolean(java.lang.String lexicalXSDBoolean)}
     *
     * <p>Legacy test case: parseBoolean001
     */
    @Test
    public void parseBoolean001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " true ";
                boolean b = DatatypeConverter.parseBoolean(str);
                if(!b){
                    throw new AssertionFailedError("\""+str+"\" --> \""+b+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseBoolean
     *
     * Tests parseBoolean002 method.
     *
     * <p>Assertion: parseBoolean method test.
     *
     * <p>Tested member: {@code public static boolean parseBoolean(java.lang.String lexicalXSDBoolean)}
     *
     * <p>Legacy test case: parseBoolean002
     */
    @Test
    public void parseBoolean002() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " 1 ";
                boolean b = DatatypeConverter.parseBoolean(str);
                if(!b){
                    throw new AssertionFailedError("\""+str+"\" --> \""+b+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseBoolean
     *
     * Tests parseBoolean003 method.
     *
     * <p>Assertion: parseBoolean method test.
     *
     * <p>Tested member: {@code public static boolean parseBoolean(java.lang.String lexicalXSDBoolean)}
     *
     * <p>Legacy test case: parseBoolean003
     */
    @Test
    public void parseBoolean003() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " 0 ";
                boolean b = DatatypeConverter.parseBoolean(str);
                if(b){
                    throw new AssertionFailedError("\""+str+"\" --> \""+b+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseBoolean
     *
     * Tests parseBoolean method.
     *
     * <p>Assertion: parseBoolean method test.
     *
     * <p>Tested member: {@code public static boolean parseBoolean(java.lang.String lexicalXSDBoolean)}
     *
     * <p>Legacy test case: parseBoolean004
     */
    @Test
    public void parseBoolean004() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " false ";
                boolean b = DatatypeConverter.parseBoolean(str);
                if(b){
                    throw new AssertionFailedError("\""+str+"\" --> \""+b+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseByte
     *
     * Tests parseByte method.
     *
     * <p>Assertion: parseByte method test.
     *
     * <p>Tested member: {@code public static byte parseByte(java.lang.String lexicalXSDByte)}
     *
     * <p>Legacy test case: parseByte001
     */
    @Test
    public void parseByte001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " 126 ";
                byte b = DatatypeConverter.parseByte(str);
                if(b != 126){
                    throw new AssertionFailedError("\""+str+"\" --> \""+b+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseQName
     *
     * Tests parseQName method.
     *
     * <p>Assertion: parseQName method test.
     *
     * <p>Tested member: {@code public static javax.xml.namespace.QName parseQName(java.lang.String lexicalXSDQName,javax.xml.namespace.NamespaceContext nsc)}
     *
     * <p>Legacy test case: parseQName001
     */
    @Test
    public void parseQName001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " xsd:element ";
                QName qname = DatatypeConverter.parseQName(str,xsdNamespaceContext);
                if(!"element".equals(qname.getLocalPart()) || !"xsd".equals(qname.getPrefix()) || !XMLConstants.W3C_XML_SCHEMA_NS_URI.equals(qname.getNamespaceURI())){
                    throw new AssertionFailedError("\""+str+"\" --> \""+qname+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseDateTime
     *
     * Tests parseDateTime method.
     *
     * <p>Assertion: parseDateTime method test.
     *
     * <p>Tested member: {@code public static java.util.Calendar parseDateTime(java.lang.String lexicalXSDDateTime)}
     *
     * <p>Legacy test case: parseDateTime001
     */
    @Test
    public void parseDateTime001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "2000-01-20T12:00:00.7+12:00";

                Calendar cal = DatatypeConverter.parseDateTime(str);
                if(cal.get(Calendar.YEAR) !=2000                   || 
                   cal.get(Calendar.MONTH) != Calendar.JANUARY     ||
                   cal.get(Calendar.DAY_OF_MONTH) != 20            ||
                   cal.get(Calendar.HOUR_OF_DAY) != 12             ||
                   cal.get(Calendar.MINUTE) != 0                   ||
                   cal.get(Calendar.SECOND) != 0                   ||
                   cal.get(Calendar.MILLISECOND) != 700            ||
                   cal.get(Calendar.ZONE_OFFSET) != 12/*hours*/*60/*minutes*/*60/*seconds*/*1000/*milliseconds*/){

                    throw new AssertionFailedError("\""+str+"\" --> \""+cal+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseBase64Binary
     *
     * Tests parseBase64Binary method.
     *
     * <p>Assertion: parseBase64Binary method test.
     *
     * <p>Tested member: {@code public static byte[] parseBase64Binary(java.lang.String lexicalXSDBase64Binary)}
     *
     * <p>Legacy test case: parseBase64Binary001
     */
    @Test
    public void parseBase64Binary001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "51IK0w==";
                byte[] bytes = new byte[]{-25,82,10,-45};
                byte[] decoded = DatatypeConverter.parseBase64Binary(str);

                StringBuffer bytesBuffer = new StringBuffer();
                for(byte b: bytes){
                    bytesBuffer.append(b).append(',');
                }
                bytesBuffer.setLength(bytesBuffer.length()-1);
                StringBuffer decodedBuffer = new StringBuffer();
                for(byte b: decoded){
                    decodedBuffer.append(b).append(',');
                }
                decodedBuffer.setLength(decodedBuffer.length()-1);
                if(bytesBuffer.length() != decodedBuffer.length() || !bytesBuffer.toString().equals(decodedBuffer.toString())){
                    throw new AssertionFailedError("\""+str+"\" ("+bytesBuffer+") --> ("+decodedBuffer+")");
                }
                return;
            }
        });

    }

    /**
     * parseHexBinary
     *
     * Tests parseHexBinary method.
     *
     * <p>Assertion: parseHexBinary method test.
     *
     * <p>Tested member: {@code public static byte[] parseHexBinary(java.lang.String lexicalXSDHexBinary)}
     *
     * <p>Legacy test case: parseHexBinary001
     */
    @Test
    public void parseHexBinary001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "E7520AD3";
                byte[] bytes = new byte[]{-25,82,10,-45};
                byte[] decoded = DatatypeConverter.parseHexBinary(str);

                StringBuffer bytesBuffer = new StringBuffer();
                for(byte b: bytes){
                    bytesBuffer.append(b).append(',');
                }
                bytesBuffer.setLength(bytesBuffer.length()-1);
                StringBuffer decodedBuffer = new StringBuffer();
                for(byte b: decoded){
                    decodedBuffer.append(b).append(',');
                }
                decodedBuffer.setLength(decodedBuffer.length()-1);
                if(bytesBuffer.length() != decodedBuffer.length() || !bytesBuffer.toString().equals(decodedBuffer.toString())){
                    throw new AssertionFailedError("\""+str+"\" ("+bytesBuffer+") --> ("+decodedBuffer+")");
                }
                return;
            }
        });

    }

    /**
     * parseUnsignedInt
     *
     * Tests parseUnsignedInt method.
     *
     * <p>Assertion: parseUnsignedInt method test.
     *
     * <p>Tested member: {@code public static long parseUnsignedInt(java.lang.String lexicalXSDUnsignedInt)}
     *
     * <p>Legacy test case: parseUnsignedInt001
     */
    @Test
    public void parseUnsignedInt001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " 126 ";
                long l = DatatypeConverter.parseUnsignedInt(str);
                if(l != 126){
                    throw new AssertionFailedError("\""+str+"\" --> \""+l+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseUnsignedShort
     *
     * Tests parseUnsignedShort method.
     *
     * <p>Assertion: parseUnsignedShort method test.
     *
     * <p>Tested member: {@code public static int parseUnsignedShort(java.lang.String lexicalXSDUnsignedShort)}
     *
     * <p>Legacy test case: parseUnsignedShort001
     */
    @Test
    public void parseUnsignedShort001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = " 65534 ";
                int i = DatatypeConverter.parseUnsignedShort(str);
                if(i != 65534){
                    throw new AssertionFailedError("\""+str+"\" --> \""+i+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseTime
     *
     * Tests parseTime method.
     *
     * <p>Assertion: parseTime method test.
     *
     * <p>Tested member: {@code public static java.util.Calendar parseTime(java.lang.String lexicalXSDTime)}
     *
     * <p>Legacy test case: parseTime001
     */
    @Test
    public void parseTime001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "03:15:25.05-03:00";

                Calendar cal = DatatypeConverter.parseDate(str);
                if(cal.get(Calendar.HOUR_OF_DAY) !=3               || 
                   cal.get(Calendar.MINUTE) != 15                  ||
                   cal.get(Calendar.SECOND) != 25                  ||
                   cal.get(Calendar.MILLISECOND) != 50             ||
                   cal.get(Calendar.ZONE_OFFSET) != -3/*hours*/*60/*minutes*/*60/*seconds*/*1000/*milliseconds*/){

                    throw new AssertionFailedError("\""+str+"\" --> \""+cal+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseDate
     *
     * Tests parseDate method.
     *
     * <p>Assertion: parseDate method test.
     *
     * <p>Tested member: {@code public static java.util.Calendar parseDate(java.lang.String lexicalXSDDate)}
     *
     * <p>Legacy test case: parseDate001
     */
    @Test
    public void parseDate001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "03:15:25.05-03:00";

                Calendar cal = DatatypeConverter.parseDate(str);
                if(cal.get(Calendar.HOUR_OF_DAY) !=3               || 
                   cal.get(Calendar.MINUTE) != 15                  ||
                   cal.get(Calendar.SECOND) != 25                  ||
                   cal.get(Calendar.MILLISECOND) != 50             ||
                   cal.get(Calendar.ZONE_OFFSET) != -3/*hours*/*60/*minutes*/*60/*seconds*/*1000/*milliseconds*/){

                    throw new AssertionFailedError("\""+str+"\" --> \""+cal+"\"");
                }
                return;
            }
        });

    }

    /**
     * parseAnySimpleType
     *
     * Tests parseAnySimpleType method.
     *
     * <p>Assertion: parseAnySimpleType method test.
     *
     * <p>Tested member: {@code public static java.lang.String parseAnySimpleType(java.lang.String lexicalXSDAnySimpleType)}
     *
     * <p>Legacy test case: parseAnySimpleType001
     */
    @Test
    public void parseAnySimpleType001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "string";
                String parsed = DatatypeConverter.parseAnySimpleType(str);
                if(!str.equals(parsed)){
                    throw new AssertionFailedError("\""+str+"\" --> \""+parsed+"\"");
                }
                return;
            }
        });

    }

    /**
     * printString
     *
     * Tests printString method.
     *
     * <p>Assertion: printString method test.
     *
     * <p>Tested member: {@code public static java.lang.String printString(java.lang.String val)}
     *
     * <p>Legacy test case: printString001
     */
    @Test
    public void printString001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String str = "string";
                String expectedResult = str;
                String printed = DatatypeConverter.printString(str);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+str+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printInteger
     *
     * Tests printInteger method.
     *
     * <p>Assertion: printInteger method test.
     *
     * <p>Tested member: {@code public static java.lang.String printInteger(java.math.BigInteger val)}
     *
     * <p>Legacy test case: printInteger001
     */
    @Test
    public void printInteger001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                BigInteger bigI = new BigInteger("12382");
                String expectedResult = bigI.toString();
                String printed = DatatypeConverter.printInteger(bigI);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+bigI+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printInt
     *
     * Tests printInt method.
     *
     * <p>Assertion: printInt method test.
     *
     * <p>Tested member: {@code public static java.lang.String printInt(int val)}
     *
     * <p>Legacy test case: printInt001
     */
    @Test
    public void printInt001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                int i = 123472;
                String expectedResult = ""+i;
                String printed = DatatypeConverter.printInt(i);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+i+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printLong
     *
     * Tests printLong method.
     *
     * <p>Assertion: printLong method test.
     *
     * <p>Tested member: {@code public static java.lang.String printLong(long val)}
     *
     * <p>Legacy test case: printLong001
     */
    @Test
    public void printLong001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                long l = 123472;
                String expectedResult = ""+l;
                String printed = DatatypeConverter.printLong(l);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+l+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printShort
     *
     * Tests printShort method.
     *
     * <p>Assertion: printShort method test.
     *
     * <p>Tested member: {@code public static java.lang.String printShort(short val)}
     *
     * <p>Legacy test case: printShort001
     */
    @Test
    public void printShort001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                short s = 23000;
                String expectedResult = ""+s;
                String printed = DatatypeConverter.printShort(s);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+s+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printDecimal
     *
     * Tests printDecimal method.
     *
     * <p>Assertion: printDecimal method test.
     *
     * <p>Tested member: {@code public static java.lang.String printDecimal(java.math.BigDecimal val)}
     *
     * <p>Legacy test case: printDecimal001
     */
    @Test
    public void printDecimal001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                BigDecimal bigD = new BigDecimal("12382.234");
                String expectedResult = bigD.toString();
                String printed = DatatypeConverter.printDecimal(bigD);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+bigD+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printFloat
     *
     * Tests printFloat method.
     *
     * <p>Assertion: printFloat method test.
     *
     * <p>Tested member: {@code public static java.lang.String printFloat(float val)}
     *
     * <p>Legacy test case: printFloat001
     */
    @Test
    public void printFloat001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                float f = 123.32442f;
                String expectedResult = ""+f;
                String printed = DatatypeConverter.printFloat(f);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+f+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printDouble
     *
     * Tests printDouble method.
     *
     * <p>Assertion: printDouble method test.
     *
     * <p>Tested member: {@code public static java.lang.String printDouble(double val)}
     *
     * <p>Legacy test case: printDouble001
     */
    @Test
    public void printDouble001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                double d = 123.32442;
                String expectedResult = ""+d;
                String printed = DatatypeConverter.printDouble(d);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+d+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printBoolean
     *
     * Tests printBoolean method.
     *
     * <p>Assertion: printBoolean method test.
     *
     * <p>Tested member: {@code public static java.lang.String printBoolean(boolean val)}
     *
     * <p>Legacy test case: printBoolean001
     */
    @Test
    public void printBoolean001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                boolean b = true;
                String expectedResult = "true";
                String printed = DatatypeConverter.printBoolean(b);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+b+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printBoolean
     *
     * Tests printBoolean method.
     *
     * <p>Assertion: printBoolean method test.
     *
     * <p>Tested member: {@code public static java.lang.String printBoolean(boolean val)}
     *
     * <p>Legacy test case: printBoolean002
     */
    @Test
    public void printBoolean002() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                boolean b = false;
                String expectedResult = "false";
                String printed = DatatypeConverter.printBoolean(b);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+b+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printByte
     *
     * Tests printByte method.
     *
     * <p>Assertion: printByte method test.
     *
     * <p>Tested member: {@code public static java.lang.String printByte(byte val)}
     *
     * <p>Legacy test case: printByte001
     */
    @Test
    public void printByte001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                byte b = 123;
                String expectedResult = ""+b;
                String printed = DatatypeConverter.printByte(b);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+b+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printQName
     *
     * Tests printQName method.
     *
     * <p>Assertion: printQName method test.
     *
     * <p>Tested member: {@code public static java.lang.String printQName(javax.xml.namespace.QName val,javax.xml.namespace.NamespaceContext nsc)}
     *
     * <p>Legacy test case: printQName001
     */
    @Test
    public void printQName001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                QName qname = new QName(XMLConstants.W3C_XML_SCHEMA_NS_URI,"element");
                String expectedResult = "xsd:element";
                String printed = DatatypeConverter.printQName(qname,xsdNamespaceContext);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+qname+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printDateTime
     *
     * Tests printDateTime method.
     *
     * <p>Assertion: printDateTime method test.
     *
     * <p>Tested member: {@code public static java.lang.String printDateTime(java.util.Calendar val)}
     *
     * <p>Legacy test case: printDateTime001
     */
    @Test
    public void printDateTime001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("GMT+12"));
                cal.set(Calendar.YEAR,2000);
                cal.set(Calendar.MONTH,Calendar.JANUARY);
                cal.set(Calendar.DAY_OF_MONTH,20);
                cal.set(Calendar.HOUR_OF_DAY,12);
                cal.set(Calendar.MINUTE,0);
                cal.set(Calendar.SECOND,0);
                cal.set(Calendar.MILLISECOND,0);
                String expectedResult = "2000-01-20T12:00:00+12:00";
                String printed = DatatypeConverter.printDateTime(cal);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+cal+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printBase64Binary
     *
     * Tests printBase64Binary method.
     *
     * <p>Assertion: printBase64Binary method test.
     *
     * <p>Tested member: {@code public static java.lang.String printBase64Binary(byte[] val)}
     *
     * <p>Legacy test case: printBase64Binary001
     */
    @Test
    public void printBase64Binary001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                byte[] bytes = new byte[]{-25,82,10,-45};
                String expectedResult = "51IK0w==";
                String printed = DatatypeConverter.printBase64Binary(bytes);
                if(!expectedResult.equals(printed)){
                    StringBuffer bytesBuffer = new StringBuffer();
                    bytesBuffer.append('(');
                    for(byte b: bytes){
                        bytesBuffer.append(b).append(',');
                    }
                    bytesBuffer.setLength(bytesBuffer.length()-1);
                    bytesBuffer.append(')');
                    throw new AssertionFailedError("\""+bytesBuffer+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printHexBinary
     *
     * Tests printHexBinary method.
     *
     * <p>Assertion: printHexBinary method test.
     *
     * <p>Tested member: {@code public static java.lang.String printHexBinary(byte[] val)}
     *
     * <p>Legacy test case: printHexBinary001
     */
    @Test
    public void printHexBinary001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                byte[] bytes = new byte[]{-25,82,10,-45};
                String expectedResult = "E7520AD3";
                String printed = DatatypeConverter.printHexBinary(bytes);
                if(!expectedResult.equals(printed)){
                    StringBuffer bytesBuffer = new StringBuffer();
                    bytesBuffer.append('(');
                    for(byte b: bytes){
                        bytesBuffer.append(b).append(',');
                    }
                    bytesBuffer.setLength(bytesBuffer.length()-1);
                    bytesBuffer.append(')');
                    throw new AssertionFailedError("\""+bytesBuffer+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printUnsignedInt
     *
     * Tests printUnsignedInt method.
     *
     * <p>Assertion: printUnsignedInt method test.
     *
     * <p>Tested member: {@code public static java.lang.String printUnsignedInt(long val)}
     *
     * <p>Legacy test case: printUnsignedInt001
     */
    @Test
    public void printUnsignedInt001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                long ui = 123;
                String expectedResult = ""+ui;
                String printed = DatatypeConverter.printUnsignedInt(ui);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+ui+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printUnsignedShort
     *
     * Tests printUnsignedShort method.
     *
     * <p>Assertion: printUnsignedShort method test.
     *
     * <p>Tested member: {@code public static java.lang.String printUnsignedShort(int val)}
     *
     * <p>Legacy test case: printUnsignedShort001
     */
    @Test
    public void printUnsignedShort001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                int us = 123;
                String expectedResult = ""+us;
                String printed = DatatypeConverter.printUnsignedShort(us);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+us+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printTime
     *
     * Tests printTime method.
     *
     * <p>Assertion: printTime method test.
     *
     * <p>Tested member: {@code public static java.lang.String printTime(java.util.Calendar val)}
     *
     * <p>Legacy test case: printTime001
     */
    @Test
    public void printTime001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("GMT+12"));
                cal.set(Calendar.YEAR,2000);
                cal.set(Calendar.MONTH,Calendar.JANUARY);
                cal.set(Calendar.DAY_OF_MONTH,20);
                cal.set(Calendar.HOUR_OF_DAY,12);
                cal.set(Calendar.MINUTE,0);
                cal.set(Calendar.SECOND,0);
                cal.set(Calendar.MILLISECOND,0);
                String expectedResult = "12:00:00+12:00";
                String printed = DatatypeConverter.printTime(cal);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+cal+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printDate
     *
     * Tests printDate method.
     *
     * <p>Assertion: printDate method test.
     *
     * <p>Tested member: {@code public static java.lang.String printDate(java.util.Calendar val)}
     *
     * <p>Legacy test case: printDate001
     */
    @Test
    public void printDate001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("GMT+12"));
                cal.set(Calendar.YEAR,2000);
                cal.set(Calendar.MONTH,Calendar.JANUARY);
                cal.set(Calendar.DAY_OF_MONTH,20);
                cal.set(Calendar.HOUR_OF_DAY,12);
                cal.set(Calendar.MINUTE,0);
                cal.set(Calendar.SECOND,0);
                cal.set(Calendar.MILLISECOND,0);
                String expectedResult = "2000-01-20+12:00";
                String printed = DatatypeConverter.printDate(cal);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+cal+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    /**
     * printAnySimpleType
     *
     * Tests printAnySimpleType method.
     *
     * <p>Assertion: printAnySimpleType method test.
     *
     * <p>Tested member: {@code public static java.lang.String printAnySimpleType(java.lang.String val)}
     *
     * <p>Legacy test case: printAnySimpleType001
     */
    @Test
    public void printAnySimpleType001() throws Exception {
        test(new DatatypeConverterTestDriver.Test(){
            public void test() {
                String anySimpleType = "string";
                String expectedResult = anySimpleType;
                String printed = DatatypeConverter.printAnySimpleType(anySimpleType);
                if(!expectedResult.equals(printed)){
                    throw new AssertionFailedError("\""+anySimpleType+"\" --> \""+printed+"\"  expected: "+expectedResult);
                }
                return;
            }
        });

    }

    // must run last: installs a dummy DatatypeConverter for the rest of the JVM; every parse*/print* case after it would fail
    /**
     * setDatatypeConverter
     *
     * Tests setDatatypeConverter method. Multiple invockations of setDatatypeConverter.
     *             No exception is thrown.
     *
     * <p>Assertion: setDatatypeConverter method test.
     *
     * <p>Tested member: {@code public static void setDatatypeConverter(DatatypeConverterInterface converter)}
     *
     * <p>Legacy test case: setDatatypeConverter001
     */
    @Test
    @Order(Integer.MAX_VALUE)
    public void setDatatypeConverter001() throws Exception {
        DatatypeConverterInterface aConverter = new DatatypeConverterInterface(){
            public String parseString(String lexicalXSDString) {
                return null;
            }

            public BigInteger parseInteger(String lexicalXSDInteger) {
                return null;
            }

            public int parseInt(String lexicalXSDInt) {
                return 0;
            }

            public long parseLong(String lexicalXSDLong) {
                return 0;
            }

            public short parseShort(String lexicalXSDShort) {
                return 0;
            }

            public BigDecimal parseDecimal(String lexicalXSDDecimal) {
                return null;
            }

            public float parseFloat(String lexicalXSDFloat) {
                return 0;
            }

            public double parseDouble(String lexicalXSDDouble) {
                return 0;
            }

            public boolean parseBoolean(String lexicalXSDBoolean) {
                return false;
            }

            public byte parseByte(String lexicalXSDByte) {
                return 0;
            }

            public QName parseQName(String lexicalXSDQName, NamespaceContext nsc) {
                return null;
            }

            public Calendar parseDateTime(String lexicalXSDDateTime) {
                return null;
            }

            public byte[] parseBase64Binary(String lexicalXSDBase64Binary) {
                return null;
            }

            public byte[] parseHexBinary(String lexicalXSDHexBinary) {
                return null;
            }

            public long parseUnsignedInt(String lexicalXSDUnsignedInt) {
                return 0;
            }

            public int parseUnsignedShort(String lexicalXSDUnsignedShort) {
                return 0;
            }

            public Calendar parseTime(String lexicalXSDTime) {
                return null;
            }

            public Calendar parseDate(String lexicalXSDDate) {
                return null;
            }

            public String parseAnySimpleType(String lexicalXSDAnySimpleType) {
                return null;
            }

            public String printString(String val) {
                return null;
            }

            public String printInteger(BigInteger val) {
                return null;
            }

            public String printInt(int val) {
                return null;
            }

            public String printLong(long val) {
                return null;
            }

            public String printShort(short val) {
                return null;
            }

            public String printDecimal(BigDecimal val) {
                return null;
            }

            public String printFloat(float val) {
                return null;
            }

            public String printDouble(double val) {
                return null;
            }

            public String printBoolean(boolean val) {
                return null;
            }

            public String printByte(byte val) {
                return null;
            }

            public String printQName(QName val, NamespaceContext nsc) {
                return null;
            }

            public String printDateTime(Calendar val) {
                return null;
            }

            public String printBase64Binary(byte[] val) {
                return null;
            }

            public String printHexBinary(byte[] val) {
                return null;
            }

            public String printUnsignedInt(long val) {
                return null;
            }

            public String printUnsignedShort(int val) {
                return null;
            }

            public String printTime(Calendar val) {
                return null;
            }

            public String printDate(Calendar val) {
                return null;
            }

            public String printAnySimpleType(String val) {
                return null;
            }
        };
        try{
            DatatypeConverter.setDatatypeConverter(aConverter);
            DatatypeConverter.setDatatypeConverter(aConverter);
        }catch(Throwable t){
            throw new AssertionFailedError("Datatype converter has thrown "+t, t);
        }
        return;

    }

    /**
     * setDatatypeConverter
     *
     * Tests setDatatypeConverter method. IllegalArgumentException is thrown
     *             when parameter is null.
     *
     * <p>Assertion: setDatatypeConverter method test.
     *
     * <p>Tested member: {@code public static void setDatatypeConverter(DatatypeConverterInterface converter)}
     *
     * <p>Legacy test case: setDatatypeConverter002
     */
    @Test
    public void setDatatypeConverter002() throws Exception {
        try{
            DatatypeConverter.setDatatypeConverter(null);
        }catch(IllegalArgumentException x){
            return;
        }catch(Throwable t){
            throw new AssertionFailedError("setDatatypeConverter with null parameter should throw IllegalArgumentException, but what thrown is "+t, t);
        }
        throw new AssertionFailedError("setDatatypeConverter with null parameter should throw IllegalArgumentException.");

    }
}
