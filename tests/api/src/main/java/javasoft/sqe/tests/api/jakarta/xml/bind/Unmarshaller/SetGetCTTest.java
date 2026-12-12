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

package javasoft.sqe.tests.api.jakarta.xml.bind.Unmarshaller;

import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.UnmarshallerHandler;
import jakarta.xml.bind.UnmarshalException;
import java.io.File;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unmarshaller  setXXX getXXX tests
 *
 * Test descriptions and specifications for Unmarshaller setXXX getXXX tests.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/Unmarshaller/SetGet.test.xml}.
 *
 * <p>Test cases marked as deleted in the JavaTest test XML are kept as commented-out
 * code: SetGet001, SetGet002, SetGet003, SetGet004.
 */
public class SetGetCTTest extends CTTestSupport {

    public SetGetCTTest() {
        super("Unmarshaller-1.xsd");
    }

    // XXX - marked as deleted (Deleted="true") in the JavaTest test XML; kept for reference
    // reason given in the test XML: setValidating is deprecated since Jakarta XML Binding. Test case deleted
    // /**
    //  * setValidating(boolean) test
    //  *
    //  * The test checks that by default, the Unmarshaller does not validate - isValidating()
    //  * returns false.
    //  *
    //  * <p>Legacy test case: SetGet001
    //  */
    // @Test
    // public void SetGet001() throws Exception {
    //     JAXBContext jc = null;
    //     Object obj = null;
    //     Unmarshaller um = null;
    //     try {
    //         jc = getJAXBContext();
    //         um = jc.createUnmarshaller();
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("Unable to create valid context or unmarshaller");
    //     }
    //     try {
    //         if (um.isValidating() == true){
    //             throw new AssertionFailedError("isValidating() returns true by default");
    //         }
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("isValidating() unexpectedly throws JAXBException");
    //     }
    //     return;
    //
    // }

    // XXX - marked as deleted (Deleted="true") in the JavaTest test XML; kept for reference
    // reason given in the test XML: setValidating is deprecated since Jakarta XML Binding. Test case deleted
    // /**
    //  * setValidating(boolean) test
    //  *
    //  * The test checks that by default, the Unmarshaller does not validate - invalid xml document
    //  * is parsed successfully, returned object is non-null, validation event handler contains no
    //  * events.
    //  *
    //  * <p>Legacy test case: SetGet002
    //  */
    // @Test
    // public void SetGet002() throws Exception {
    //     JAXBContext jc = null;
    //     Object obj = null;
    //     Unmarshaller um = null;
    //     try {
    //         jc = getJAXBContext();
    //         um = jc.createUnmarshaller();
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("Unable to create valid context or unmarshaller");
    //     }
    //     MyValidationEventHandler veh = new MyValidationEventHandler();
    //     try {
    //         um.setEventHandler(veh);
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("setEventHandler(handler) unexpectedly throws JAXBException");
    //     }
    //     try {
    //         if ((obj = um.unmarshal(getDocumentURL("unmarshal-bad.xml"))) == null){
    //             throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
    //         }
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") throws JAXBException, despite of switched off by default validation");
    //     }
    //     try {
    //         if (((MyValidationEventHandler)um.getEventHandler()).hasEvents()){
    //             throw new AssertionFailedError("unmarshalling validation is switched off by default, but validation event handler received events");
    //         }
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("getEventHandler() throws JAXBException unexpectedly");
    //     }
    //     try {
    //          if (um.isValidating()){
    //              throw new AssertionFailedError("isValidating() returns true after unmarshalling with default false validation");
    //          }
    //          um.setValidating(false);
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("setValidating(false) or isValidating() unexpectedly throws JAXBException");
    //     }
    //     return;
    //
    //
    // }

    // XXX - marked as deleted (Deleted="true") in the JavaTest test XML; kept for reference
    // reason given in the test XML: setValidating is deprecated since Jakarta XML Binding. Test case deleted
    // /**
    //  * setValidating(boolean) test
    //  *
    //  * The test checks that setValidating(true) specifies that the default validation mechanism of
    //  * the Unmarshaller should validate during unmarshal operations - isValidating() returns true.
    //  *
    //  * <p>Legacy test case: SetGet003
    //  */
    // @Test
    // public void SetGet003() throws Exception {
    //     JAXBContext jc = null;
    //     Object obj = null;
    //     Unmarshaller um = null;
    //     try {
    //         jc = getJAXBContext();
    //         um = jc.createUnmarshaller();
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("Unable to create valid context or unmarshaller");
    //     }
    //     try {
    //         um.setValidating(true);
    //         if (um.isValidating() == false){
    //             throw new AssertionFailedError("isValidating() returns false after setValidating(true)");
    //         }
    //         um.setValidating(true);
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("isValidating() or setValidating(true) unexpectedly throws JAXBException");
    //     }
    //     return;
    //
    //
    // }

    // XXX - marked as deleted (Deleted="true") in the JavaTest test XML; kept for reference
    // reason given in the test XML: setValidating is deprecated since Jakarta XML Binding. Test case deleted
    // /**
    //  * setValidating(boolean) test
    //  *
    //  * The test checks that setValidating(true) specifies that the default validation mechanism of
    //  * the Unmarshaller should validate during unmarshal operations - invalid xml document can not be
    //  * unmarshalled, custom validation event handler returning false is registered, unmarshal(File)
    //  * should throw UnmarshalException.
    //  *
    //  * <p>Legacy test case: SetGet004
    //  */
    // @Test
    // public void SetGet004() throws Exception {
    //     JAXBContext jc = null;
    //     Object obj = null;
    //     Unmarshaller um = null;
    //     try {
    //         jc = getJAXBContext();
    //         um = jc.createUnmarshaller();
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("Unable to create valid context or unmarshaller");
    //     }
    //     try {
    //         um.setValidating(true);
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("setValidating(true) unexpectedly throws JAXBException");
    //     }
    //     MyValidationEventHandler veh = new MyValidationEventHandler();
    //     try {
    //         um.setEventHandler(veh);
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("setEventHandler(handler) unexpectedly throws JAXBException");
    //     }
    //     try {
    //         obj = um.unmarshal(getDocumentURL("unmarshal-bad.xml"));
    //         throw new AssertionFailedError("validation is set to true, validation event handler returns false, invalid document is unmarshalled, unmarshal throws no JAXBException");
    //     } catch (UnmarshalException ue){
    //         try {
    //             if (!((MyValidationEventHandler)um.getEventHandler()).hasEvents()){
    //                 throw new AssertionFailedError("for invalid xml document, validation set to true, validation event hadler contains no events");
    //             }
    //         } catch (JAXBException je){
    //             throw new AssertionFailedError("getEventHandler() throws JAXBException unexpectedly");
    //         }
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") throws unexpected JAXBException");
    //     }
    //     try {
    //          if (!um.isValidating()){
    //              throw new AssertionFailedError("isValidating() returns false after unmarshalling with validation set to true");
    //          }
    //          um.setValidating(true);
    //     } catch (JAXBException je){
    //         throw new AssertionFailedError("setValidating(true) or isValidating() unexpectedly throws JAXBException");
    //     }
    //     return;
    //
    //
    // }

    /**
     * getEventHandler() test
     *
     * The test checks that getEventHandler() returns the default event handler - non-null value.
     *
     * <p>Legacy test case: SetGet005
     */
    @Test
    public void SetGet005() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            if (um.getEventHandler() == null){
                throw new AssertionFailedError("getEventHandler() returns null instead of default event handler");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("getEventHandler() unexpectedly throws JAXBException");
        }
        return;


    }

    /**
     * setEventHandler(), getEventHandler() test
     *
     * The test checks that setEventHandler() registers validation event handler - getEventHandler()
     * returns registered value.
     *
     * <p>Legacy test case: SetGet006
     */
    @Test
    public void SetGet006() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        MyValidationEventHandler veh = new MyValidationEventHandler();
        try {
            um.setEventHandler(veh);
            if (um.getEventHandler() != veh){
                throw new AssertionFailedError("getEventHandler() returns not registered event handler");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("getEventHandler() or setEventHandler() unexpectedly throws JAXBException");
        }
        return;


    }

    /**
     * getUnmarshallerHandler() test
     *
     * The test checks that getUnmarshallerHandler() returns the unmarshaller handler object - a non-null object.
     *
     * <p>Legacy test case: SetGet007
     */
    @Test
    public void SetGet007() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        if (um.getUnmarshallerHandler() == null){
            throw new AssertionFailedError("getUnmarshallerHandler() returns null");
        }
        return;


    }

    /**
     * getUnmarshallerHandler() test
     *
     * The test checks that for different unmarshallers getUnmarshallerHandler() returns different unmarshaller handler objects.
     *
     * <p>Legacy test case: SetGet008
     */
    @Test
    public void SetGet008() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um1 = null, um2 = null;
        UnmarshallerHandler umh1 = null, umh2 = null;

        try {
            jc = getJAXBContext();
            um1 = jc.createUnmarshaller();
            um2 = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        if ((umh1 = um1.getUnmarshallerHandler()) == null){
            throw new AssertionFailedError("getUnmarshallerHandler() returns null");
        }
        if ((umh2 = um2.getUnmarshallerHandler()) == null){
            throw new AssertionFailedError("getUnmarshallerHandler() returns null");
        }
        if (umh1 == umh2){
            throw new AssertionFailedError("two different unmarshallers: getUnmarshallerHandler() returns the same object");
        }
        return;


    }

    /**
     * setListener(),getListener() test
     *
     * The test checks that getListener() returns previously set listener or null if null has been set.
     *
     * <p>Legacy test case: SetGet009
     */
    @Test
    public void SetGet009() throws Exception {
        JAXBContext jc = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }

        class ListenerStub extends Unmarshaller.Listener{
            private String _refName;
            public ListenerStub(String refName){
                _refName = refName;
            }

            public String toString(){
                return super.toString()+" ref: "+_refName;
            }
        }

        ListenerStub ls1 = new ListenerStub("ls1");
        ListenerStub ls2 = new ListenerStub("ls2");

        um.setListener(ls1);
        if(ls1 != um.getListener()){
            throw new AssertionFailedError("Cannot set listener: getListener() returned: "+um.getListener());
        }
        um.setListener(ls2);
        if(ls2 != um.getListener()){
            throw new AssertionFailedError("Cannot reset listener: getListener() returned: "+um.getListener());
        }
        um.setListener(null);
        if(um.getListener() != null){
            throw new AssertionFailedError("Cannot reset listener to null: getListener() returned: "+um.getListener());
        }
        return;

    }
}
