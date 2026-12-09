#!/usr/bin/env bash
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
game="$(realpath "$1")"; emulator="$(realpath "$2")"; out="$(realpath -m "$3")"
mkdir -p "$out"; cd "$out"
pulseaudio --start --exit-idle-time=-1
pactl load-module module-null-sink sink_name=research rate=16000 channels=1 >/dev/null
pactl set-default-sink research
export PULSE_SINK=research
# Raw monitor is used for analysis then deleted; only metrics/logs are retained.
raw="$(mktemp)"
date +%s%3N > capture-start.txt
parec --device=research.monitor --raw --format=s16le --rate=16000 --channels=1 --latency-msec=20 > "$raw" 2> capture.log &
rec=$!
java --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED -javaagent:"${MOTION_AGENT:?}"="$out/motion.csv" -jar "$emulator" "file://$game" 176 208 3 > emulator.log 2>&1 &
pid=$!
trap 'kill "$pid" "$rec" 2>/dev/null || true; rm -f "$raw"' EXIT
snap(){ import -window root "$1.png"; }
key(){ xdotool keydown "$1"; sleep .16; xdotool keyup "$1"; sleep "${2:-1}"; }
sleep 15
win="$(xdotool search --onlyvisible --pid "$pid" | tail -1)"
xdotool windowfocus --sync "$win"
xdotool mousemove --window "$win" 120 120 click 1
snap 00-start
key q 2
snap 01-sound-enabled
for i in $(seq 1 8); do key 5 .8; done
sleep 6; key 5 2; key 5 10
snap 02-ready
key q .05
python3 "$here/flight-controller.py" &
cpid=$!
for i in $(seq 1 12); do sleep 6; snap "flight-$i"; done
wait "$cpid"
key w .5; snap 03-pause
kill "$pid" 2>/dev/null || true
wait "$pid" 2>/dev/null || true
sleep 1
kill "$rec" 2>/dev/null || true
wait "$rec" 2>/dev/null || true
python3 "$here/analyze-playback.py" "$game" "$raw"
