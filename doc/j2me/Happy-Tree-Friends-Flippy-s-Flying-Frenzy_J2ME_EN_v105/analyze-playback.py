#!/usr/bin/env python3
import csv, hashlib, json, math, statistics, struct, sys, zipfile
from pathlib import Path
jar,raw=map(Path,sys.argv[1:3])
with zipfile.ZipFile(jar) as z:
    names={hashlib.sha256(z.read(n)).hexdigest():Path(n).name for n in z.namelist() if n.startswith("res/sfx/") and not n.endswith("/")}
events=[]
for line in Path("emulator.log").read_text(errors="replace").splitlines():
    if line.startswith("RESEARCH_AUDIO,"):
        _,stamp,kind,digest,codec,extra=line.split(",",5)
        events.append(dict(epoch_ms=int(stamp),kind=kind,file=names.get(digest,digest),codec=codec,detail=extra))
def rows(path):return list(csv.DictReader(open(path)))
req=rows("audio-requests.csv");frames=rows("render-timing.csv");hits=rows("hits.csv");motion=rows("motion.csv")
data=raw.read_bytes();pcm=struct.unpack("<%dh"%(len(data)//2),data[:len(data)//2*2])
block=320
rms=[math.sqrt(sum(v*v for v in pcm[i:i+block])/len(pcm[i:i+block])) for i in range(0,len(pcm),block)]
starts=[e for e in events if e["kind"]=="start"]
returns=[r for r in req if r["phase"]=="return"]
active=[r for r in motion if r["mode"]=="0" and r["node"]=="0"]
valid=[(a,b) for a,b in zip(hits[::2],hits[1::2]) if a["phase"]=="0" and b["phase"]=="1" and int(b["damage"])>int(a["damage"])]
# Pair by same logical step; rendered timestamp is completion of drawing, not physical screen output.
fmap={}
for f in frames:fmap.setdefault(f["step"],[]).append(int(f["epoch_ms"]))
lat=[]
for q in req:
    if q["phase"]=="request" and q["step"] in fmap and int(q["step"])>=0:
        a=int(q["epoch_ms"]);c=[b-a for b in fmap[q["step"]] if b>=a]
        if c:lat.append(min(c))
report=dict(loaded=sorted({e["file"] for e in events if e["kind"]=="load"}),played=sorted({e["file"] for e in starts}),play_starts=len(starts),play_errors=[e for e in events if e["kind"]=="error" or (e["kind"]=="end" and e["detail"]!="0")],requests=len(returns),accepted=sum(r["accepted"]=="true" for r in returns),rejected=sum(r["accepted"]=="false" for r in returns),active_steps=len(active),valid_collision_events=len(valid),rendered_frames=len(frames),same_step_request_to_draw_ms=dict(n=len(lat),median=statistics.median(lat) if lat else None,min=min(lat) if lat else None,max=max(lat) if lat else None),capture_seconds=len(pcm)/16000,peak=max(map(abs,pcm),default=0),non_silent_20ms_blocks=sum(v>20 for v in rms),vibration_requests=sum(r["phase"]=="vibration_request" for r in req))
Path("playback-events.json").write_text(json.dumps(events,indent=2))
Path("playback-report.json").write_text(json.dumps(report,indent=2))
print(json.dumps(report,indent=2))
assert len(report["loaded"])==10, "not all media loaded"
assert starts and report["non_silent_20ms_blocks"]>10, "no actual audio signal"
assert active and valid, "no actual scoring gameplay"
assert len(report["played"])>=2 and any(x.endswith(".amr") for x in report["played"]), "no sound-effect playback"
assert not report["play_errors"],"audio adapter error"
