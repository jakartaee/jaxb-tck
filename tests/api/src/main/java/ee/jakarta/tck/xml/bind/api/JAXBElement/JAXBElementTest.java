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

package javasoft.sqe.tests.api.jakarta.xml.bind.JAXBElement;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import java.io.PrintWriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Provides JAXBElement implementation tests
 *
 * <p>Tested class: {@code jakarta.xml.bind.JAXBElement}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/JAXBElement/JAXBElement.test.xml}.
 */
@Tag("runtime")
public class JAXBElementTest {

    /** Output of the test (was the JavaTest "ref" writer). */
    private final PrintWriter ref = new PrintWriter(System.out, true);

    QName name = new QName("LocalPart");

    void assertT( boolean val, String msg ){
        if( !val )
            throw new RuntimeException(msg);
    }



    /**
     * <p>Assertion: Construct an xml element instance.
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        try {
            {
                JAXBElement<Long> e = new JAXBElement<Long>(name, Long.class, null, 5L);
                assertT( name.equals( e.getName() ), "names are not equal" );
                assertT( Long.class == e.getDeclaredType(), "declaredTypes are not equal" );
                assertT( JAXBElement.GlobalScope.class == e.getScope(), "scopes are not equal" );
                assertT( e.getValue().equals( 5L ), "values are not equal" );
                assertT( e.isGlobalScope(), "scope isn't global" );
                assertT( !e.isNil(), "value is nil" );
            }
            {
                JAXBElement<String> e = new JAXBElement<String>(name, String.class, JAXBElement.GlobalScope.class, "5");
                assertT( name.equals( e.getName() ), "names are not equal" );
                assertT( String.class == e.getDeclaredType(), "declaredTypes are not equal" );
                assertT( JAXBElement.GlobalScope.class == e.getScope(), "scopes are not equal" );
                assertT( "5".equals( e.getValue() ), "values are not equal" );
                assertT( e.isGlobalScope(), "scope isn't global" );
                assertT( !e.isNil(), "value is nil" );
            }
            {
                JAXBElement<Integer> e = new JAXBElement<Integer>(name, Integer.class, 5);
                assertT( name.equals( e.getName() ), "names are not equal" );
                assertT( Integer.class == e.getDeclaredType(), "declaredTypes are not equal" );
                assertT( JAXBElement.GlobalScope.class == e.getScope(), "scopes are not equal" );
                assertT( e.getValue().equals( 5 ), "values are not equal" );
                assertT( e.isGlobalScope(), "scope isn't global" );
                assertT( !e.isNil(), "value is nil" );
            }
        } catch( Exception x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * <p>Assertion: Set whether this element has nil content.
     *
     * <p>Legacy test case: setNil001
     */
    @Test
    public void setNil001() throws Exception {
        try {
            JAXBElement<Long> e = new JAXBElement<Long>(name, Long.class, null, 5L);
            assertT( !e.isNil(), "value is nil" );
            e.setNil(true);
            assertT( e.isNil(), "value isn't nil" );
            e.setNil(false);
            assertT( !e.isNil(), "value is nil" );
        } catch( Exception x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * <p>Assertion: Set the content model and attributes of this xml element. When this property is set to null, isNil() must by true.
     *
     * <p>Legacy test case: setValue001
     */
    @Test
    public void setValue001() throws Exception {
        try {
            JAXBElement<Long> e = new JAXBElement<Long>(name, Long.class, null, 5L);
            assertT( e.getValue().equals( 5L ), "values are not equal 1" );
            e.setValue( 6L );
            assertT( e.getValue().equals( 6L ), "values are not equal 2" );
            e.setValue( null );
            assertT( e.isNil(), "value isn't nil" );
        } catch( Exception x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }
}
