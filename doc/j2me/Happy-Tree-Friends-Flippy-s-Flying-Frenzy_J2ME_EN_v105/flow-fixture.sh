#!/usr/bin/env bash
set -euo pipefail
game="$(realpath "$1")"; emulator="$(realpath "$2")"; out="$(realpath -m "$3")"
mkdir -p "$out"; cd "$out"
java -Dflow.width="$WIDTH" -Dflow.height="$HEIGHT" -Dsun.reflect.inflationThreshold=2147483647 --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED -javaagent:"${MOTION_AGENT:?}"="$out/motion.csv" -jar "$emulator" "file://$game" "${WIDTH:?}" "${HEIGHT:?}" 2 > emulator.log 2>&1 &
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
grep -q FLOW_FIXTURE_FINISHED emulator.log
# Re-launch with same working directory and RMS. Probe verifies at controller construction.
timeout 80s java -Dflow.restart=true -Dsun.reflect.inflationThreshold=2147483647 --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED -javaagent:"${MOTION_AGENT:?}"="$out/restart-motion.csv" -jar "$emulator" "file://$game" "$WIDTH" "$HEIGHT" 2 > restart.log 2>&1 &
pid=$!
sleep 12
if kill -0 "$pid" 2>/dev/null; then
  win="$(xdotool search --onlyvisible | tail -1)"
  xdotool windowfocus --sync "$win"
  xdotool mousemove --window "$win" 120 120 click 1
  key w 2
  for i in $(seq 1 8); do key 5 .8; done
fi
wait "$pid"
python3 - <<'PY'
import csv
r=list(csv.DictReader(open("flow.csv")))
assert len(r)>=25 and all(x["passed"]=="true" for x in r),r
s=dict(csv.reader(open("restart.csv")))
assert len(s)==4 and set(s.values())=={"true"},s
print(len(r),"flow assertions and 4 restart assertions passed")
PY
