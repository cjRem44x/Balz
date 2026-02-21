#!/bin/bash

#####################################################################
# Balz Game Run Script
# Author: CJ Remillard (cjRem44x on Github)
#
# Description: Runs the Balz game project
#####################################################################

# project directories
cd ..
proj=$(pwd)
bin="$proj/bin"
lib="$proj/lib"
src="$proj/src"

args=""
test_args=""

# Run application
echo ""
echo "========================================="
echo "  Starting Game"
echo "========================================="
echo ""

cd "$bin" || exit
java main.java.Main "$args"

# Return to project root
cd "$proj" || exit
