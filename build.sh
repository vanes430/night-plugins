#!/usr/bin/env bash
# NightPlugins monorepo build (Gradle): every project produces exactly one jar,
# collected into target/jars/. Extra args are passed to Gradle,
# e.g. ./build.sh --offline
set -euo pipefail

cd "$(dirname "$0")"

JAVA_MAJOR="$(java -version 2>&1 | head -1 | sed -E 's/.*version "([0-9]+).*/\1/')"
if [ -n "$JAVA_MAJOR" ] && [ "$JAVA_MAJOR" -lt 25 ]; then
    echo "ERROR: Java 25+ is required to compile against the Minecraft 26.1.2 API." >&2
    echo "Current Java major: $JAVA_MAJOR (set JAVA_HOME to a JDK 25+)" >&2
    exit 1
fi

./gradlew collectJars --console=plain "$@"

echo ""
echo "===== Done. Final jars in target/jars/ ====="
ls -lh target/jars/
