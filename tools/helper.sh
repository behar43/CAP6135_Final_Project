#!/bin/bash
#Author: Ben Prishtina
#Purpose: Semester Project
#Class: CAP 6135 Malware and Software Vulnerability and Analysis

# save where script was launched from
orig_dir=$(pwd)"/uploads"

cd "$HOME" || exit 1

echo "Searching for ARDIANS..."

dir=$(find . -type d -name "ARDIANS" 2>/dev/null | head -n 1)

if [ -z "$dir" ]; then
    echo "ARDIANS not found"
    exit 1
fi

echo "Found: $dir"
echo "Copying files to: $orig_dir"

# copy only files (non-recursive)
find "$dir" -maxdepth 1 -type f -exec cp {} "$orig_dir" \;

echo "Done."

