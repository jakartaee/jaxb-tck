/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2008, 2018 Oracle and/or its affiliates. All rights reserved.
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
package ee.jakarta.tck.xml.bind.tools;

import jakarta.activation.DataHandler;

import java.io.File;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Wrapper to generate schema in sameJVM mode. It invokes the schema
 * generate method that is supplied by SUN's reference implementation.
 *
 * @author  Leonid Kuskov
 * @version 1.9
 */
public class SchemaGen implements SchemaGenTool {

    /**
     * Invokes  the SUN implemented internal tool to perform schema generation.
     *
     * @param javaFiles Java source files
     * @param outDir output directory of the schema file(s)
     * @param out   not used: the tool writes to {@code System.out}
     * @param err   not used: the tool writes to {@code System.err}
     * @return      The result of the command
     */
    public int generate(String[] javaFiles, File outDir,
            final PrintStream out, final PrintStream err) throws Exception {
        if (javaFiles == null || javaFiles.length == 0) {
            throw new IllegalArgumentException("No java file(s) specified.");
        }

        List<String> args = new ArrayList<>();
        // The generator only adds the API of XML Binding itself to the class path of the sources.
        args.add("-cp");
        args.add(new File(DataHandler.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getPath());
        args.add("-d");
        args.add(outDir.getAbsolutePath());
        args.addAll(Arrays.asList(javaFiles));

        // reflection: tests/commons has no dependency on the RI
        Class<?> generator = Class.forName("com.sun.tools.jxc.SchemaGenerator");
        try {
            return (Integer) generator.getMethod("run", String[].class)
                    .invoke(null, (Object) args.toArray(new String[0]));
        } catch (InvocationTargetException e) {
            throw new Exception("The schemagen invoker SchemaGenerator.run(" + args + ") failed", e.getCause());
        }
    }
}
