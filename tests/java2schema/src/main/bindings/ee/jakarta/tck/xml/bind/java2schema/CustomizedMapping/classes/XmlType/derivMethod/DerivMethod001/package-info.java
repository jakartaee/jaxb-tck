/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2003, 2020 Oracle and/or its affiliates. All rights reserved.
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

@XmlSchema( 
     namespace = "http://www.example.com/DerivMethod",
     xmlns = { @XmlNs( prefix = "dm", 
                       namespaceURI="http://www.example.com/DerivMethod") }
          )   
@XmlAccessorType(PUBLIC_MEMBER)
package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.derivMethod.DerivMethod001;

import jakarta.xml.bind.annotation.XmlSchema;
import jakarta.xml.bind.annotation.XmlNs;
import jakarta.xml.bind.annotation.XmlAccessorType;
import static jakarta.xml.bind.annotation.XmlAccessType.PUBLIC_MEMBER;
