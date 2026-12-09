#!/usr/bin/env python3
"""Read-only reference JAR level statistics; no original asset or layout export."""
import collections, json, struct, sys, zipfile
from pathlib import Path
jar=Path(sys.argv[1]) if len(sys.argv)>1 else Path(__file__).resolve().parent.with_suffix(".jar")
out=[]
with zipfile.ZipFile(jar) as z:
    for level in range(1,19):
        data=z.read(f"res/REAL-LEVEL{level}")
        assert len(data)%4==0
        ints=list(struct.unpack(f">{len(data)//4}i",data))
        header=ints[:7]
        records=[]
        i=7
        while i<len(ints):
            assert i+1<len(ints)
            count=6 if ints[i+1]<0 else 3
            assert i+count<=len(ints),(level,i)
            a=ints[i:i+count]
            records.append((a[0],a[2] if count==6 else a[1],count))
            i+=count
        assert header[0]==len(records)
        obs=[r for r in records if r[0]!=101]
        gaps=sorted(b[1]-a[1] for a,b in zip(obs,obs[1:]))
        assert not gaps or gaps[0]>=0
        out.append(dict(level=level,header=header,bytes=len(data),records=len(records),obstacles=len(obs),scenery=len(records)-len(obs),long_records=sum(r[2]==6 for r in records),types=dict(sorted(collections.Counter(r[0] for r in obs).items())),median_gap_upper=gaps[len(gaps)//2] if gaps else None,obstacles_per_1000px=round(len(obs)*1000/header[1],3)))
print(json.dumps(out,ensure_ascii=False,indent=2))
