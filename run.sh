#!/bin/bash

# Usage: ./run.sh YourJavaFile.java

if [ $# -ne 1 ]; then
  echo "Usage: $0 YourJavaFile.java"
  exit 1
fi

JAVA_FILE="$1"
CLASS_NAME=$(basename "$JAVA_FILE" .java)

# Compile the Java file
javac "$JAVA_FILE"
if [ $? -ne 0 ]; then
  echo "Compilation failed."
  exit 1
fi

# Run the compiled class
java "$CLASS_NAME"