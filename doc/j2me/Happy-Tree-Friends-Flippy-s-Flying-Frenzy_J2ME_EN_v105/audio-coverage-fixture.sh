#!/usr/bin/env bash
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
game="$(realpath "$1")"; emulator="$(realpath "$2")"; out="$(realpath -m "$3")"
mkdir -p "$out"; cd "$out"
pulseaudio --start --exit-idle-time=-1
pactl load-module module-null-sink sink_name=research rate=16000 channels=1 >/dev/null
pactl set-default-sink research
export PULSE_SINK=research
java -Dsun.reflect.inflationThreshold=2147483647 --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED -javaagent:"${MOTION_AGENT:?}"="$out/motion.csv" -jar "$emulator" "file://$game" 176 208 3 > emulator.log 2>&1 &
pid=$!
trap 'kill "$pid" 2>/dev/null || true' EXIT
key(){ xdotool keydown "$1"; sleep .16; xdotool keyup "$1"; sleep "${2:-1}"; }
sleep 15
win="$(xdotool search --onlyvisible --pid "$pid" | tail -1)"
xdotool windowfocus --sync "$win"
xdotool mousemove --window "$win" 120 120 click 1
key q 2
for i in $(seq 1 8); do key 5 .8; done
sleep 6; key 5 2; key 5 10
import -window root ready.png
key q .05
wait "$pid"
grep -q AUDIO_COVERAGE_FINISHED emulator.log
python3 "$here/verify-audio-coverage.py" "$game"
