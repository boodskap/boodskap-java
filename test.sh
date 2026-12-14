#!/usr/bin/env bash
# The tests of the Java library, with the JDK alone: javac, then a runner of our own. Nothing is downloaded.
# Needs: a JDK (11 or newer), node, the data services (pnpm data:up) and the simulator built.
#   ./test.sh                 every test
#   ./test.sh --only=Json     the tests whose name holds a word
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
root="$(cd "$here/../.." && pwd)"
out="$(mktemp -d "${TMPDIR:-/tmp}/boodskap-java.XXXXXX")"
trap 'rm -rf "$out"' EXIT

# The client is the one the API's document gives today (when the document is built).
if [ -f "$root/apps/api/dist/openapi.json" ]; then node "$root/sdks/tools/generate-java.mjs" --check; fi

mkdir -p "$out/main" "$out/test"
# Java 11's language and library, so Android and older servers can use what is built here.
find "$here/src/main/java" -name '*.java' > "$out/main.txt"
javac --release 11 -Xlint:all -Werror -encoding UTF-8 -d "$out/main" @"$out/main.txt"
find "$here/src/test/java" -name '*.java' > "$out/test.txt"
javac -Xlint:all -Werror -encoding UTF-8 -cp "$out/main" -d "$out/test" @"$out/test.txt"

java -Dfile.encoding=UTF-8 -Dboodskap.root="$root" -Dboodskap.classes="$out/main" -cp "$out/main:$out/test" boodskap.TestRunner \
  boodskap.JsonTest boodskap.FakeTest boodskap.DocsTest boodskap.SdkTest boodskap.ApiClientTest "$@"
