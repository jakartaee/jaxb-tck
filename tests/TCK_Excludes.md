---
# Copyright (c) 2026 Contributors to the Eclipse Foundation
#
# This program and the accompanying materials are made available under the
# terms of the Eclipse Public License v. 2.0, which is available at
# http://www.eclipse.org/legal/epl-2.0.
#
# This Source Code may also be made available under the following Secondary
# Licenses when the conditions for such availability set forth in the
# Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
# version 2 with the GNU Classpath Exception, which is available at
# https://www.gnu.org/software/classpath/license.html.
#
# SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
#
# Surefire reads this file (excludesFile): one test class or method per line, any other text only in headings.
---

# Excluded tests

## 6484841, ri_bug

    javasoft.sqe.tests.api.jakarta.xml.bind.Binder.BinderCTTest#updateXML003

## 6733227, ri_spec_bug

    javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.JAXBContextTest#newInstance008a

## 6732214, ri_bug

    javasoft.sqe.tests.schema_bind.bind_factoryMethod.factoryMethod00101m1Test

## 7308669, test_bug

    javasoft.sqe.tests.attrdecl.ad_name.ad_name00115.ad_name00115.AD_name00115Test
