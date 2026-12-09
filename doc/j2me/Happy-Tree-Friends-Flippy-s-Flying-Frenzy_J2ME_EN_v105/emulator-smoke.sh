#!/usr/bin/env bash
set -euo pipefail
game="$(realpath "$1")"
emulator="$(realpath "$2")"
out="$(realpath -m "$3")"
mkdir -p "$out"
cd "$out"
java -jar "$emulator" "file://$game" 176 208 3 > emulator.log 2>&1 &
pid=$!
trap 'kill "$pid" 2>/dev/null || true' EXIT
snap() { import -window root "$1.png"; printf '%s %s\n' "$(date -u +%FT%T.%NZ)" "$1" >> timeline.txt; }
key() { xdotool key "$1"; sleep "${2:-1}"; }
sleep 12
kill -0 "$pid"
xdotool search --onlyvisible --pid "$pid" > windows.txt
win="$(tail -1 windows.txt)"
xdotool windowfocus --sync "$win"
snap 00-startup
key Return 3
snap 01-enter
key Return 3
snap 02-selection
key Return 12
snap 03-loading
key q 3
snap 04-softkey
# Capture both input and release, without claiming that the game has entered play.
for i in 1 2 3; do
  xdotool keydown Return
  sleep 0.65
  snap "05-hold-$i"
  xdotool keyup Return
  sleep 0.65
  snap "06-release-$i"
done
key w 1
snap 07-pause-attempt
kill -0 "$pid"
echo "Capture complete; screenshots need visual review to establish game state."
