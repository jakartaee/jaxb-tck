#!/bin/bash -x
#
# Copyright (c) 2026 Contributors to the Eclipse Foundation.
#
# This program and the accompanying materials are made available under the
# terms of the Eclipse Public License v. 2.0, which is available at
# https://www.eclipse.org/legal/epl-2.0.
#
# This Source Code may also be made available under the following Secondary
# Licenses when the conditions for such availability set forth in the
# Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
# version 2 with the GNU Classpath Exception, which is available at
# https://www.gnu.org/software/classpath/license.html.
#
# SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0

#
# Runs the TCK on macOS.
#
# run_jaxbtck.sh needs no edits for macOS; this only provides defaults for
# the variables that the docker environment sets, then runs it.
#

if [ -z "$WORKSPACE" ]; then
  export WORKSPACE=$(cd "$(dirname "$0")/.." && pwd)
fi

if [ -z "$JDK11_HOME" ]; then
  export JDK11_HOME=${JAVA_HOME}
fi

if [ -z "$ANT_HOME" ]; then
  export ANT_HOME=$(dirname "$(dirname "$(which ant)")")
fi

if [ -z "$TCK_CONCURRENCY" ]; then
  export TCK_CONCURRENCY=8
fi

exec bash -x $WORKSPACE/docker/run_jaxbtck.sh
