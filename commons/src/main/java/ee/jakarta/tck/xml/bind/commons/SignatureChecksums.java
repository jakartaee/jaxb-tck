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

package javasoft.sqe.tests.api.jakarta.xml.bind;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * SHA-256 checksums of the signature files that {@link SignatureGenerator} writes.
 *
 * <p>The signature files are generated again in every build, with the schema compiler of the reference
 * implementation. A checked-in list of their checksums shows when a build generates different ones, for
 * example after an update of the reference implementation or of the API.
 *
 * <p>The list has the format of {@code sha256sum}: one line per file, the checksum, two spaces, and the path
 * relative to the directory of the signature files, with {@code /} as the separator.
 *
 * <p>The checksum covers what the signature check compares, so that it is the same with every JDK and system:
 * line ends are ignored, and so are the lines of hidden members ({@code hfds}, {@code hcls}), which the check
 * doesn't compare. JDK 17 records the hidden fields of {@code java.lang.Enum} for release 17, newer JDKs don't.
 * So the checksums differ from those of {@code sha256sum} for such files.
 */
final class SignatureChecksums {

    private SignatureChecksums() {
    }

    /** The checksums of the files, by their path relative to {@code root}. */
    static Map<String, String> compute(Path root, Collection<Path> files) throws IOException {
        Map<String, String> checksums = new TreeMap<>();
        for (Path file : files) {
            String name = root.relativize(file).toString().replace(File.separatorChar, '/');
            checksums.put(name, checksum(file));
        }
        return checksums;
    }

    private static String checksum(Path file) throws IOException {
        String content = Files.readAllLines(file, StandardCharsets.UTF_8).stream()
                .filter(line -> !line.startsWith("hfds ") && !line.startsWith("hcls "))
                .map(line -> line + "\n")
                .collect(Collectors.joining());
        try {
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(sha.digest(content.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    static Map<String, String> read(Path list) throws IOException {
        Map<String, String> checksums = new TreeMap<>();
        int number = 0;
        for (String line : Files.readAllLines(list, StandardCharsets.UTF_8)) {
            number++;
            if (line.isBlank()) {
                continue;
            }
            if (!line.matches("[0-9a-f]{64}  \\S.*")) {
                throw new IllegalStateException(list + ", line " + number + ": not \"<sha-256>  <path>\": " + line);
            }
            if (checksums.put(line.substring(66), line.substring(0, 64)) != null) {
                throw new IllegalStateException(list + ", line " + number + ": the path is repeated: " + line);
            }
        }
        return checksums;
    }

    static void write(Path list, Map<String, String> checksums) throws IOException {
        StringBuilder text = new StringBuilder();
        checksums.forEach((name, checksum) -> text.append(checksum).append("  ").append(name).append('\n'));
        Files.writeString(list, text, StandardCharsets.UTF_8);
    }

    /** The differences, one per line; empty if there are none. */
    static List<String> compare(Map<String, String> expected, Map<String, String> actual) {
        List<String> differences = new ArrayList<>();
        for (String name : union(expected, actual)) {
            String e = expected.get(name);
            String a = actual.get(name);
            if (e == null) {
                differences.add("new:     " + name);
            } else if (a == null) {
                differences.add("missing: " + name);
            } else if (!e.equals(a)) {
                differences.add("changed: " + name);
            }
        }
        return differences;
    }

    private static Collection<String> union(Map<String, String> a, Map<String, String> b) {
        TreeSet<String> names = new TreeSet<>(a.keySet());
        names.addAll(b.keySet());
        return names;
    }
}
