#!/usr/bin/env bash
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
jar="$here/../Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105.jar"
out="${1:-$here/output}"
mkdir -p "$out/java" "$out/bytecode" "$out/metadata"
: "${CFR_JAR:?Set CFR_JAR to a local CFR 0.152 jar}"
java -jar "$CFR_JAR" "$jar" --outputdir "$out/java" --silent true > "$out/metadata/cfr.log" 2>&1
jar tf "$jar" > "$out/metadata/jar-entries.txt"
sha256sum "$jar" > "$out/metadata/sha256.txt"
while IFS= read -r entry; do
  [[ "$entry" == *.class ]] || continue
  cls="${entry%.class}"
  cls="${cls//\//.}"
  javap -classpath "$jar" -p -c -s -l -constants "$cls" > "$out/bytecode/$cls.txt"
done < "$out/metadata/jar-entries.txt"
test -s "$out/java/FlippysFlyingFrenzy.java"
test -s "$out/bytecode/h.txt"
test -s "$out/bytecode/l.txt"
echo "Research output: $out"
