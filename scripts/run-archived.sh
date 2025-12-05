#!/bin/bash

#####################################################################
# Run Archived Version Script
# Author: CJ Remillard (cjRem44x on Github)
#####################################################################

echo "========================================="
echo "  Balz v0.x (Archived Original)"
echo "========================================="
echo ""

cd ..
proj=$(pwd)
bin="$proj/bin"

cd "$bin" || exit
java archived.Main
