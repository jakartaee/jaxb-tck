/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2003, 2021 Oracle and/or its affiliates. All rights reserved.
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

package javasoft.sqe.tests.api.signaturetest;

import javasoft.sqe.tests.api.jakarta.xml.bind.TempFiles;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * API signature verification of the {@code jakarta.xml.bind} package and its subpackages.
 *
 * <p>Replaces the JavaTest {@code SigTestWrapper}. The signature file is a classpath
 * resource next to this class; it can be overridden with the {@code sigtest} system
 * property (resource name, relative to this class).
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/signaturetest/jakarta.xml.bind.test.xml}.
 */
@Tag("runtime")
@Tag("cttest")
@Tag("positive")
public class SignatureTest extends com.sun.tdk.signaturetest.SignatureTest {

    private static final String PACKAGE = "jakarta.xml.bind";
    private static final String SIG_FILE_NAME = System.getProperty("sigtest", PACKAGE + ".sig");

    private static final String[] EXCLUDE_JDK_CLASSES = {
            "java.util.Map",
            "java.lang.Object",
            "java.io.ByteArrayInputStream",
            "java.io.InputStream",
            "java.lang.Deprecated",
            "java.io.Writer",
            "java.io.OutputStream",
            "java.util.List",
            "java.util.Collection",
            "java.lang.instrument.IllegalClassFormatException",
            "javax.transaction.xa.XAException",
            "javax.xml.transform.sax",
            "java.lang.annotation.Repeatable",
            "java.lang.InterruptedException",
            "java.lang.CloneNotSupportedException",
            "java.lang.Throwable",
            "java.lang.Thread",
            "java.lang.Enum",
            "java.lang.constant.Constable",
            "jdk.internal.*",
            "org.xml.sax"
    };

    /**
     * API Signature verification of the jakarta.xml.bind package and its subpackages.
     *
     * <p>Legacy test case: jakarta.xml.bind
     */
    @Test
    @DisplayName("jakarta.xml.bind")
    public void jakarta_xml_bind() throws IOException {
        Path file = TempFiles.createFile("jakarta-xml-bind-", ".sig");
        try (InputStream in = SignatureTest.class.getResourceAsStream(SIG_FILE_NAME)) {
            assertNotNull(in, "Missing signature resource " + SIG_FILE_NAME);
            Files.copy(in, file, REPLACE_EXISTING);
            checkSignature(file);
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private void checkSignature(Path file) throws IOException {
        List<String> args = new ArrayList<>();
        args.add("-Package");
        args.add(PACKAGE);
        args.add("-FileName");
        args.add(file.toString());
        for (String exclude : EXCLUDE_JDK_CLASSES) {
            args.add("-IgnoreJDKClass");
            args.add(exclude);
        }
        try (StringWriter out = new StringWriter(); PrintWriter writer = new PrintWriter(out, true)) {
            run(args.toArray(new String[0]), writer, null);
            assertTrue(isPassed(), () -> SIG_FILE_NAME + "\n" + out);
        }
    }
}
