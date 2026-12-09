#!/usr/bin/env bash
set -euo pipefail
game="$(realpath "$1")"; emulator="$(realpath "$2")"; out="$(realpath -m "$3")"
mkdir -p "$out"; cd "$out"
java -Dsun.reflect.inflationThreshold=2147483647 --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED -javaagent:"${MOTION_AGENT:?}"="$out/motion.csv" -jar "$emulator" "file://$game" 176 208 3 > emulator.log 2>&1 &
pid=$!
trap 'kill "$pid" 2>/dev/null || true' EXIT
key(){ xdotool keydown "$1"; sleep 0.16; xdotool keyup "$1"; sleep "${2:-1}"; }
sleep 12
win="$(xdotool search --onlyvisible --pid "$pid" | tail -1)"
xdotool windowfocus --sync "$win"
xdotool mousemove --window "$win" 120 120 click 1
import -window root 00-start.png
key w 2
for i in $(seq 1 8); do key 5 .8; done
sleep 6; key 5 2; key 5 10
import -window root 01-ready.png
key q .1
wait "$pid"
python3 - <<'PY'
import csv
with open('special.csv') as f: rows=list(csv.DictReader(f))
assert len(rows)==42
assert {(int(r['type']),r['actor']) for r in rows}=={(i,a) for i in range(1,22) for a in ('body','craft')}
assert all(r['status']=='ok' for r in rows)
print("42 isolated original-engine contact fixtures completed")
PY
