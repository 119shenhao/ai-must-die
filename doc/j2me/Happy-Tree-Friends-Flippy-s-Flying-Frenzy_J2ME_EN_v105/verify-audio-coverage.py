#!/usr/bin/env python3
import csv,hashlib,json,sys,zipfile
from pathlib import Path
with zipfile.ZipFile(sys.argv[1]) as z:
    names={hashlib.sha256(z.read(n)).hexdigest():Path(n).name for n in z.namelist() if n.startswith("res/sfx/") and not n.endswith("/")}
events=[]
vib=[]
for l in Path("emulator.log").read_text(errors="replace").splitlines():
    if l.startswith("RESEARCH_AUDIO,"):
        _,t,kind,digest,codec,extra=l.split(",",5)
        events.append(dict(t=int(t),kind=kind,file=names.get(digest,digest),detail=extra))
    elif l.startswith("RESEARCH_VIBRATION,"):
        vib.append(l)
rows=list(csv.DictReader(open("audio-coverage.csv")))
checks=list(csv.DictReader(open("coverage-checks.csv")))
assert len(rows)==10 and {r["file"] for r in rows}==set(names.values())
assert all(r["passed"]=="true" for r in checks) and len(checks)==28,(len(checks),checks)
for r in rows:
    relevant=[e for e in events if int(r["start_ms"])<=e["t"]<=int(r["end_ms"])]
    starts=[e for e in relevant if e["kind"]=="start"]
    assert len(starts)==1 and starts[0]["file"]==r["file"],(r,starts)
    assert any(e["kind"]=="end" and e["file"]==r["file"] and e["detail"]=="0" for e in relevant),r
    assert int(r["peak"])>20 and int(r["non_silent_blocks"])>0 and r["accepted"]=="true",r
assert not [e for e in events if e["kind"]=="error" or (e["kind"]=="end" and e["detail"]!="0")]
# Isolate the fixture's explicit calls; earlier gameplay may have called vibrate.
assert len(vib)>=2 and vib[-2:]==["RESEARCH_VIBRATION,100","RESEARCH_VIBRATION,100"],vib
report=dict(verified_files=len(rows),checks=len(checks),vibration_api_calls_fixture=2,clips=rows,limits="Virtual monitor only; no physical haptics or calibrated screen/audio latency.")
Path("coverage-report.json").write_text(json.dumps(report,indent=2))
print(json.dumps(report,indent=2))
