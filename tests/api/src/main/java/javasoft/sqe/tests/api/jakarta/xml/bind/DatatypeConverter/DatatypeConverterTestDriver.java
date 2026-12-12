/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2003, 2020 Oracle and/or its affiliates. All rights reserved.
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

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import static org.junit.jupiter.api.Assertions.fail;

/**
 * Runs a {@link Test} from inside {@code XmlAdapter.unmarshal}, i.e. while the
 * JAXB runtime is unmarshalling a document, and reports its outcome afterwards.
 *
 * <p>JUnit version of the JavaTest driver: {@link Test#test()} signals failure by
 * throwing (e.g. {@code fail(..)}) instead of returning a {@code Status}.
 */
public class DatatypeConverterTestDriver extends XmlAdapter<String, String> {

    public static class Test {
        public void test() throws Exception {
        }
    }

    private static Test __test;
    private static boolean __ran;
    private static Throwable __throwable;

    public static void init(Test test) {
        __test = test;
        __ran = false;
        __throwable = null;
    }

    public static Test getTest() {
        return __test;
    }

    @Override
    public String unmarshal(String value) {
        try {
            __ran = true;
            __test.test();
        } catch (Throwable t) {
            __throwable = t;
        }
        return value;
    }

    @Override
    public String marshal(String value) {
        return value;
    }

    /** Fails the calling JUnit test if the driven test failed or did not run. */
    public static void verify() {
        if (__throwable instanceof AssertionError) {
            throw (AssertionError) __throwable;
        }
        if (__throwable != null) {
            fail("Unexpected exception: " + __throwable, __throwable);
        }
        if (!__ran) {
            fail("The test was not run: the adapter was not called during unmarshalling");
        }
    }
}
