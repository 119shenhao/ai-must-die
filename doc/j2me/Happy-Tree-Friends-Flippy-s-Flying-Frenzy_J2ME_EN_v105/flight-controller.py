#!/usr/bin/env python3
"""Closed-loop input test for the original game; read-only runtime observations."""
import csv, pathlib, subprocess, time
p = pathlib.Path("motion.csv")
start = time.monotonic()
pressed = False
def fire(on):
    global pressed
    if on != pressed:
        subprocess.run(["xdotool", "keydown" if on else "keyup", "5"], check=True)
        pressed = on
with open("controller.csv", "w", newline="", buffering=1) as f:
    writer=csv.writer(f)
    writer.writerow(["elapsed_s","step","target_y","anchor_y","vertical_px_per_step","fire_command","mode","lives","score","damage"])
    try:
        fire(True)
        while time.monotonic()-start < 24:
            t=time.monotonic()-start
            # Alternate safe upper/lower targets, then hold a low target to sample obstacles.
            target=([80,125,90,145,110,145][min(5,int(t//4))])
            try:
                with p.open() as src:
                    rows=[r for r in csv.DictReader(src) if r.get("node")=="0" and r.get("vy_fp") is not None]
                if not rows:
                    time.sleep(.08)
                    continue
                r=rows[-1]
                y=int(r["y_fp"])/256
                v=int(r["vertical_fp"])/256
                if r["mode"]=="1":
                    fire(False)
                    if int(r["lives"])<=0: break
                    subprocess.run(["xdotool","key","q"],check=True)
                    time.sleep(.25)
                elif r["mode"]=="0":
                    fire(y+3*v>target)
                else:
                    fire(False)
                writer.writerow([round(t,3),r["step"],target,y,v,int(pressed),r["mode"],r["lives"],r["score"],r["damage"]])
            except (ValueError, OSError, KeyError):
                pass
            time.sleep(.08)
    finally:
        fire(False)
