#!/bin/bash

echo "Compiling Java files..."
javac *.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo ""
    echo "Running the program..."
    echo "========================"
    java Main
else
    echo "Compilation failed!"
    exit 1
fi
