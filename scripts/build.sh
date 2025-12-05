#!/bin/bash

#####################################################################
# Balz Game Build Script
# Author: CJ Remillard (cjRem44x on Github)
#
# Description: Compiles and runs the Balz game project
#####################################################################

echo "========================================="
echo "  Balz Game Build System (NEW Version)"
echo "========================================="
echo ""
echo "NOTE: To build both versions, use build-all.sh"
echo ""

# project directories
cd ..
proj=$(pwd)
bin="$proj/bin"
lib="$proj/lib"
src="$proj/src"

args=""
test_args=""

# Clean build directory
echo "[BUILD] Cleaning build directory..."
rm -rf "$bin"
mkdir -p "$bin"

# java source directory
java="$src/main/java"

# Compile java app
echo "[BUILD] Compiling game source files..."
cd "$java" || exit

javac24 -d "$bin" \
    game/config/*.java \
    game/entities/*.java \
    game/input/*.java \
    game/renderer/*.java \
    game/engine/*.java \
    game/*.java \
    *.java

if [ $? -ne 0 ]; then
    echo "[ERROR] Compilation failed!"
    exit 1
fi

echo "[BUILD] Compilation successful!"

# Compile tests (optional)
if [ -d "$src/test/java" ]; then
    echo "[BUILD] Compiling test files..."
    java_test="$src/test/java"
    cd "$java_test" || exit
    javac24 -d "$bin" *.java

    if [ $? -ne 0 ]; then
        echo "[WARNING] Test compilation failed, continuing..."
    fi
fi

# Run application
echo ""
echo "========================================="
echo "  Starting Game"
echo "========================================="
echo ""

cd "$bin" || exit
java24 main.java.Main "$args"

# Return to project root
cd "$proj" || exit

echo ""
echo "[BUILD] Build script completed"
