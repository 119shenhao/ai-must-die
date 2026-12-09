#!/usr/bin/env python3
"""Audit original media in a temporary directory, never export assets into the repo."""
import csv, hashlib, json, math, re, struct, subprocess, sys, tempfile, zipfile, zlib
from pathlib import Path
jar,source,out=map(Path,sys.argv[1:4]);out.mkdir(parents=True,exist_ok=True)
s=source.read_text();m=re.search(r'new String\[\]\[\]\s*\{(.*?)\};',s,re.S)
assert m
names=[re.findall(r'"([^"]+\.kspr)"',g) for g in re.findall(r'\{([^{}]+)\}',m.group(1))]
assert len(names)==5
packs=['intro','ingame','giggles','cuddles','toothy']
sprites=[];issues=[];audio=[]
def check_png(data):
    assert data[:8]==b'\x89PNG\r\n\x1a\n'
    p=8;size=None;idat=b''
    while p<len(data):
        n=struct.unpack_from('>I',data,p)[0];typ=data[p+4:p+8];chunk=data[p+8:p+8+n]
        assert len(chunk)==n and p+n+12<=len(data)
        assert zlib.crc32(typ+chunk)==struct.unpack_from('>I',data,p+8+n)[0]
        if typ==b'IHDR':size=struct.unpack_from('>II',chunk)
        if typ==b'IDAT':idat+=chunk
        p+=n+12
        if typ==b'IEND':break
    assert size and typ==b'IEND' and p==len(data)
    zlib.decompress(idat)
    return size
with zipfile.ZipFile(jar) as z,tempfile.TemporaryDirectory() as tmp:
    tmp=Path(tmp);assert z.testzip() is None
    for pack,expected in zip(packs,names):
        data=z.read(f'res/{pack}.dat');pos=0
        for name in expected:
            if pos+8>len(data):
                issues.append(dict(pack=pack,name=name,error='missing record',offset=pos));continue
            h=data[pos:pos+8];pos+=8;count,typ=h[2:4];w,ht=struct.unpack('>HH',h[4:8])
            try:
                assert typ==17,(typ,pos)
                dims=[]
                for i in range(count):
                    n=struct.unpack_from('>I',data,pos)[0];pos+=4
                    assert n>0 and pos+n<=len(data)
                    dims.append(check_png(data[pos:pos+n]));pos+=n
                sprites.append(dict(pack=pack,name=name,frames=count,width=w,height=ht,png_sizes=dims))
            except Exception as e:
                issues.append(dict(pack=pack,name=name,error=repr(e),offset=pos));break
        if pos!=len(data):issues.append(dict(pack=pack,error='remaining bytes',remaining=len(data)-pos))
    for name in sorted(z.namelist()):
        if not name.startswith('res/sfx/') or name.endswith('/'):continue
        path=tmp/Path(name).name;path.write_bytes(z.read(name))
        if path.suffix.lower()=='.amr':
            pcm=subprocess.check_output(['ffmpeg','-v','error','-i',str(path),'-f','s16le','-ac','1','-ar','8000','-'])
            samples=struct.unpack('<%dh'%(len(pcm)//2),pcm)
            audio.append(dict(name=path.name,codec='AMR',bytes=path.stat().st_size,samples=len(samples),duration_ms=len(samples)/8,peak=max(map(abs,samples)),rms=round(math.sqrt(sum(x*x for x in samples)/len(samples)),2),pcm_sha256=hashlib.sha256(pcm).hexdigest()))
        elif path.suffix.lower()=='.mid':
            assert path.read_bytes()[:4]==b'MThd'
            wav=tmp/'midi.wav'
            subprocess.run(['timidity',str(path),'-Ow','-o',str(wav)],check=True,stdout=subprocess.DEVNULL)
            pcm=subprocess.check_output(['ffmpeg','-v','error','-i',str(wav),'-f','s16le','-ac','1','-ar','8000','-'])
            samples=struct.unpack('<%dh'%(len(pcm)//2),pcm)
            audio.append(dict(name=path.name,codec='MIDI synthesized',bytes=path.stat().st_size,samples=len(samples),duration_ms=len(samples)/8,peak=max(map(abs,samples)),rms=round(math.sqrt(sum(x*x for x in samples)/len(samples)),2),pcm_sha256=hashlib.sha256(pcm).hexdigest()))
    assert len(audio)==10 and all(a['peak']>0 for a in audio)
    for entry in ['res/htflogo.png','res/icon.png','res/logo.png','res/splash1.png','res/splash2.png','res/splash3.png']:
        if entry in z.namelist():check_png(z.read(entry))
report=dict(jar_sha256=hashlib.sha256(jar.read_bytes()).hexdigest(),expected_sprites=sum(map(len,names)),parsed_sprites=len(sprites),png_frames=sum(s['frames'] for s in sprites),sprite_issues=issues,audio=audio,sprites=sprites)
(out/'asset-audit.json').write_text(json.dumps(report,indent=2))
print(json.dumps({k:v for k,v in report.items() if k!='sprites'},indent=2))
