#!/bin/sh

SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
cd "$SCRIPT_DIR"

JAVAC=${1:-javac}
if ! command -v "$JAVAC" >/dev/null 2>&1; then
    echo "Error: Could not find javac at \"$JAVAC\"." >&2
    echo "Install a JDK, add javac to PATH, or pass the javac path as an argument." >&2
    exit 1
fi

JAVAC=$(command -v "$JAVAC")
JDK_BIN=$(dirname "$JAVAC")
if [ -x "$JDK_BIN/java" ]; then
    JAVA="$JDK_BIN/java"
else
    JAVA=java
fi

mkdir -p compiled

echo "Compiling..."
if ! find src -type f -name '*.java' -exec "$JAVAC" -d compiled {} +; then
    echo "Compilation failed." >&2
    exit 1
fi

echo "Running Main..."
echo
"$JAVA" -cp compiled horse.Main
