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

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * Prints the results of all test groups of a run as one table and exits with 1
 * if a test failed or had an error.
 * <p>
 * Run as a single source file: {@code java Summary.java <bin directory> <start of the run> <summary file>}.
 * The start of the run is an ISO-8601 instant; reports older than it are from an
 * earlier run, and their test group counts as not run.
 */
public class Summary {

    private static final String FORMAT = "%-20s %8s %9s %8s %8s%n";

    public static void main(String... args) throws Exception {
        Path bin = Path.of(args[0]);
        // the timestamp has seconds only: a report of the same second counts
        long start = Instant.parse(args[1]).toEpochMilli() - 1000;
        Path summaryFile = Path.of(args[2]);

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        DocumentBuilder db = dbf.newDocumentBuilder();

        List<Path> groups = new ArrayList<>();
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(bin, "tck-tests-*")) {
            ds.forEach(p -> {
                if (Files.isDirectory(p)) {
                    groups.add(p);
                }
            });
        }
        groups.sort(null);

        StringBuilder table = new StringBuilder();
        List<String> failed = new ArrayList<>();
        long[] total = new long[4];
        table.append(String.format(FORMAT, "Test group", "Tests", "Failures", "Errors", "Skipped"));
        for (Path group : groups) {
            String name = group.getFileName().toString().substring("tck-tests-".length());
            List<Path> reports = reports(group.resolve("target/surefire-reports"), start);
            if (reports.isEmpty()) {
                table.append(String.format(FORMAT, name, "not run", "", "", ""));
                continue;
            }
            long[] counts = new long[4];
            for (Path report : reports) {
                Element suite = db.parse(report.toFile()).getDocumentElement();
                counts[0] += number(suite, "tests");
                counts[1] += number(suite, "failures");
                counts[2] += number(suite, "errors");
                counts[3] += number(suite, "skipped");
                NodeList cases = suite.getElementsByTagName("testcase");
                for (int i = 0; i < cases.getLength(); i++) {
                    Element tc = (Element) cases.item(i);
                    String kind = tc.getElementsByTagName("failure").getLength() > 0 ? "FAILURE"
                            : tc.getElementsByTagName("error").getLength() > 0 ? "ERROR" : null;
                    if (kind != null) {
                        failed.add(String.format("  %-8s %s: %s#%s", kind, name,
                                tc.getAttribute("classname"), tc.getAttribute("name")));
                    }
                }
            }
            for (int i = 0; i < total.length; i++) {
                total[i] += counts[i];
            }
            table.append(row(name, counts));
        }
        table.append(row("Total", total));
        if (!failed.isEmpty()) {
            table.append(System.lineSeparator()).append("Failed tests:").append(System.lineSeparator());
            failed.forEach(f -> table.append(f).append(System.lineSeparator()));
        }
        boolean ok = total[1] + total[2] == 0;
        table.append(System.lineSeparator())
                .append(ok ? "TCK RESULT: PASSED" : "TCK RESULT: FAILED, " + (total[1] + total[2]) + " test(s) failed")
                .append(System.lineSeparator());

        Files.createDirectories(summaryFile.toAbsolutePath().getParent());
        Files.writeString(summaryFile, table, StandardCharsets.UTF_8);
        PrintStream out = System.out;
        out.println();
        out.print(table);
        out.println("Summary written to " + summaryFile.toAbsolutePath());
        System.exit(ok ? 0 : 1);
    }

    private static List<Path> reports(Path dir, long start) throws IOException {
        List<Path> reports = new ArrayList<>();
        if (Files.isDirectory(dir)) {
            try (DirectoryStream<Path> ds = Files.newDirectoryStream(dir, "TEST-*.xml")) {
                for (Path p : ds) {
                    if (Files.getLastModifiedTime(p).toMillis() >= start) {
                        reports.add(p);
                    }
                }
            }
        }
        return reports;
    }

    private static long number(Element e, String attribute) {
        String value = e.getAttribute(attribute);
        return value.isEmpty() ? 0 : Long.parseLong(value);
    }

    private static String row(String name, long[] counts) {
        return String.format(FORMAT, name, counts[0], counts[1], counts[2], counts[3]);
    }
}
