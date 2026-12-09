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
        while time.monotonic()-start < 55:
            t=time.monotonic()-start
            # Alternate safe upper/lower targets, then hold a low target to sample obstacles.
            target=([90,115,125,100,120,130][int(t//6)%6])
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
                    # Use the most recent obstacle geometry snapshot as a hint, not a state override.
                    try:
                        with open("obstacles.csv") as ob:
                            obs=[o for o in csv.DictReader(ob) if o.get("h") is not None]
                        if obs:
                            newest=max(int(o["step"]) for o in obs)
                            bx=int(r["body_x"])
                            nearby=[o for o in obs if int(o["step"])==newest and int(o["type"]) in range(1,22) and int(o["type"])!=13 and -8<=int(o["x"])-bx<=90]
                            if nearby:
                                o=min(nearby,key=lambda o: abs(int(o["x"])-bx-22))
                                target=max(48,min(130,int(o["y"])+max(0,int(o["h"]))/2-(int(r["body_y"])-y)))
                    except (OSError,ValueError,KeyError):
                        pass
                    fire(y+3*v>target)
                else:
                    fire(False)
                writer.writerow([round(t,3),r["step"],target,y,v,int(pressed),r["mode"],r["lives"],r["score"],r["damage"]])
            except (ValueError, OSError, KeyError):
                pass
            time.sleep(.08)
    finally:
        fire(False)
