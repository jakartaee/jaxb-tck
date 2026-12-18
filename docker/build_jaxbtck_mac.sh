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
# Builds the TCK on macOS.
#
# The make definitions in jaxb-tck/build/Defs*.mk default to the Linux
# (docker) environment, where all tools live in /usr/bin. On macOS some
# of them are in /bin only, so point the definitions there and then run
# the regular build script.
#
# Note: this edits jaxb-tck/build/Defs.mk and Defs.SFBay.mk in place.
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

DEFS=$WORKSPACE/jaxb-tck/build/Defs.mk
DEFS_ENV=$WORKSPACE/jaxb-tck/build/Defs.SFBay.mk

for tool in CHMOD CAT CP DATE KSH LS MKDIR MV PS PWD TEST; do
  cmd=$(echo $tool | tr '[:upper:]' '[:lower:]')
  sed -i '' "s#^${tool}[[:space:]]*=[[:space:]]*.*#${tool} = /bin/${cmd}#g" $DEFS
done
sed -i '' 's#^RM[[:space:]]*=[[:space:]]*.*#RM = /bin/rm -rf#g' $DEFS
sed -i '' 's#^PWD[[:space:]]*=[[:space:]]*.*#PWD = /bin/pwd#g' $DEFS_ENV

exec bash -x $WORKSPACE/docker/build_jaxbtck.sh
