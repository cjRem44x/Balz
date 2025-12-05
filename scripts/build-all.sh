#!/bin/bash

#####################################################################
# Balz Game Build Script - Build Both Versions
# Author: CJ Remillard (cjRem44x on Github)
#
# Description: Compiles both the new and archived versions
#####################################################################

echo "========================================="
echo "  Balz Game - Building All Versions"
echo "========================================="
echo ""

# Project directories
cd ..
proj=$(pwd)
bin="$proj/bin"
src="$proj/src"

# Clean build directory
echo "[BUILD] Cleaning build directory..."
rm -rf "$bin"
mkdir -p "$bin"

# Compile new version
echo ""
echo "[BUILD] Compiling NEW version (Complete Breakout Game)..."
java_src="$src/main/java"
cd "$java_src" || exit

javac24 -d "$bin" \
    game/config/*.java \
    game/entities/*.java \
    game/input/*.java \
    game/renderer/*.java \
    game/engine/*.java \
    game/*.java \
    *.java

if [ $? -ne 0 ]; then
    echo "[ERROR] New version compilation failed!"
    exit 1
fi
echo "[BUILD] ✓ New version compiled successfully!"

# Compile archived version
echo ""
echo "[BUILD] Compiling ARCHIVED version (v0.x Original)..."
javac24 -d "$bin" \
    archived/app/v0/*.java \
    archived/*.java

if [ $? -ne 0 ]; then
    echo "[ERROR] Archived version compilation failed!"
    exit 1
fi
echo "[BUILD] ✓ Archived version compiled successfully!"

# Return to project root
cd "$proj" || exit

echo ""
echo "========================================="
echo "  BUILD COMPLETE!"
echo "========================================="
echo ""
echo "Both versions are ready to play:"
echo ""
echo "NEW VERSION (Complete Breakout):"
echo "  cd bin"
echo "  java main.java.Main"
echo ""
echo "ARCHIVED VERSION (v0.x Original):"
echo "  cd bin"
echo "  java archived.Main"
echo ""
