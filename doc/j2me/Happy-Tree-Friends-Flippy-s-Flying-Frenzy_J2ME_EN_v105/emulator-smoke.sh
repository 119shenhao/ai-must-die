#!/usr/bin/env bash
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
game="$(realpath "$1")"
emulator="$(realpath "$2")"
out="$(realpath -m "$3")"
mkdir -p "$out"
cd "$out"
java --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED -javaagent:"${MOTION_AGENT:?}"="$out/motion.csv" -jar "$emulator" "file://$game" 176 208 3 > emulator.log 2>&1 &
pid=$!
trap 'kill "$pid" 2>/dev/null || true' EXIT
snap() { import -window root "$1.png"; printf '%s %s\n' "$(date -u +%FT%T.%NZ)" "$1" >> timeline.txt; }
key() { xdotool keydown "$1"; sleep 0.16; xdotool keyup "$1"; sleep "${2:-1}"; }
sleep 12
kill -0 "$pid"
xdotool search --onlyvisible --pid "$pid" > windows.txt
win="$(tail -1 windows.txt)"
xdotool windowfocus --sync "$win"
xdotool mousemove --window "$win" 120 120 click 1
snap 00-startup
key w 2
snap 01-sound-off
if cmp -s 00-startup.png 01-sound-off.png; then
  echo "Sound prompt did not change; trying left softkey."
  key q 2
  snap 01-sound-retry
fi
for i in $(seq 1 8); do
  key 5 0.8
  snap "02-intro-$i"
done
sleep 6
snap 03-menu-attempt
key 5 2
snap 04-selection-attempt
key 5 10
snap 04-loading-attempt
# Ready dialog was observed at this exact stage in round 2.
snap 04-ready
xdotool keydown q
sleep 0.12
xdotool keyup q
python3 "$here/flight-controller.py" &
controller_pid=$!
for i in $(seq 1 26); do
  sleep 2
  snap "05-controlled-flight-$i"
done
wait "$controller_pid"
key w 1
snap 07-pause-attempt
# Fail explicitly unless motion data from active gameplay was actually recorded.
python3 - <<'PY'
import csv
with open("motion.csv") as f:
    rows=list(csv.DictReader(f))
active=[r for r in rows if r["mode"]=="0" and r["paused"]=="0"]
assert len(active)>=60, f"insufficient active rows: {len(active)}"
assert {r["fire"] for r in active}=={"0","1"}, "missing input transition"
assert len({r["camera_x"] for r in active})>5, "missing camera movement"
print(f"Captured {len(active)} active node samples; {len({r['step'] for r in active})} update steps")
with open("hits.csv") as f:
    hits=list(csv.DictReader(f))
with open("obstacles.csv") as f:
    objects=list(csv.DictReader(f))
print("Event rows:",len(hits),"Layout rows:",len(objects),"Distinct hit object indices:",len({r["index"] for r in hits}),"Max combo:",max((int(r["combo"]) for r in hits),default=0))
assert objects, "missing obstacle snapshots"
assert hits, "no obstacle hit events captured"
assert len(hits)%2==0, "unpaired hit entry/exit"
PY
kill -0 "$pid"
sha256sum ./*.png > screenshot-sha256.txt
if [ "$(cut -d" " -f1 screenshot-sha256.txt | sort -u | wc -l)" -lt 2 ]; then
  echo "ERROR: identical captures; no visual progress established" >&2
  exit 1
fi
echo "Capture complete; gameplay state still requires visual review."
