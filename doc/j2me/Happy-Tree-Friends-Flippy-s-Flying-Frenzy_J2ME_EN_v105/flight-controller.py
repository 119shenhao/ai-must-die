#!/usr/bin/env python3
"""Collision-centre-aware closed-loop keyboard test; no gameplay state writes."""
import csv, pathlib, subprocess, time
p=pathlib.Path("motion.csv")
start=time.monotonic()
pressed=False
def fire(on):
    global pressed
    if on!=pressed:
        subprocess.run(["xdotool","keydown" if on else "keyup","5"],check=True)
        pressed=on
def snapshot():
    with open("obstacles.csv") as f:
        rows=[r for r in csv.DictReader(f) if r.get("shape") is not None]
    if not rows:return []
    s=max(int(r["step"]) for r in rows)
    return [r for r in rows if int(r["step"])==s]
with open("controller.csv","w",newline="",buffering=1) as f:
    w=csv.writer(f)
    w.writerow(["elapsed_s","step","target_y","anchor_y","vertical_px_per_step","fire_command","mode","lives","score","damage","target_index","target_cx","target_cy","reason","craft_x","craft_y","body_x","body_y"])
    try:
        fire(True)
        while time.monotonic()-start<75:
            t=time.monotonic()-start
            try:
                with p.open() as src:
                    rows=[r for r in csv.DictReader(src) if r.get("node")=="0" and r.get("vy_fp") is not None]
                if not rows:
                    time.sleep(.05);continue
                r=rows[-1]
                y=int(r["y_fp"])/256
                v=int(r["vertical_fp"])/256
                bx,by,cx,cy=map(int,[r["body_x"],r["body_y"],r["craft_x"],r["craft_y"]])
                target=100.0
                chosen=None
                reason="cruise"
                if int(r["lives"])<=0:break
                if r["mode"]=="1":
                    fire(False)
                    subprocess.run(["xdotool","key","q"],check=True)
                    time.sleep(.22)
                    reason="retry"
                elif r["mode"]=="0" and r["crash"]=="0":
                    obs=snapshot()
                    # Round 7 aimed at sprite rectangles instead of collision centres.
                    # Only use known circular targets with reachable vertical centres.
                    near=[o for o in obs if int(o["shape"])==0 and int(o["type"]) in (5,6,18) and int(o["cy"])>=78 and -4<=int(o["cx"])-bx<=120]
                    if near:
                        chosen=min(near,key=lambda o:int(o["cx"]))
                        oy=int(chosen["cy"])
                        # The suspended body usually lies ~32 pixels below the anchor.
                        # Aim slightly above the actual centre, preserving craft clearance.
                        offset=max(20,min(36,by-y))
                        target=max(43,min(149,oy-4-offset))
                        reason="body-contact"
                    # Safety guard: the aircraft must remain well above any circular target
                    # during its approach, even if body positioning would otherwise be optimal.
                    for o in obs:
                        if int(o["shape"])!=0:continue
                        ox,oy,rad=int(o["cx"]),int(o["cy"]),int(o["cw"])/2
                        if -35<=ox-cx<=50 and oy>=78:
                            # Measured craft centre ~14px above the anchor. Conservative 24px craft radius + 4px margin.
                            cap=oy-rad-24-4+14
                            if target>cap:
                                target=max(38,cap)
                                reason="craft-clearance"
                    fire(y+4*v>target)
                else:
                    fire(False)
                    reason="crash-or-menu"
                w.writerow([round(t,3),r["step"],round(target,3),round(y,3),round(v,3),int(pressed),r["mode"],r["lives"],r["score"],r["damage"],chosen["index"] if chosen else "",chosen["cx"] if chosen else "",chosen["cy"] if chosen else "",reason,cx,cy,bx,by])
            except (ValueError,OSError,KeyError):
                pass
            time.sleep(.05)
    finally:
        fire(False)
