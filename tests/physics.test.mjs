import test from 'node:test';
import assert from 'node:assert/strict';
import {FixedClock} from '../.test-build/engine/clock.js';
import {Rope} from '../.test-build/physics/rope.js';
import {Flight} from '../.test-build/game/flight.js';
test('fixed clock is independent of 60/120 fps render cadence',()=>{
  const run=fps=>{const clock=new FixedClock();let n=0;for(let i=0;i<fps;i++)clock.advance(1/fps,()=>n++);return n;};
  assert.equal(run(60),120);assert.equal(run(120),120);
});
test('fixed clock limits catch-up work',()=>{let n=0;new FixedClock().advance(60,()=>n++);assert.equal(n,8);});
test('rope remains finite and attached with bounded segment error',()=>{
  const r=new Rope({x:100,y:200});
  for(let i=0;i<1200;i++)r.step({x:100,y:200+20*Math.sin(i/120)},1/120);
  assert.equal(r.points[0].x,100);
  assert.ok(r.points.every(p=>Number.isFinite(p.x)&&Number.isFinite(p.y)));
  for(let i=1;i<r.points.length;i++)assert.ok(Math.abs(Math.hypot(r.points[i].x-r.points[i-1].x,r.points[i].y-r.points[i-1].y)-15)<2);
});
test('hold climbs, release descends; flight remains in bounds',()=>{
  const f=new Flight();for(let i=0;i<120;i++)f.step(1/120,true);assert.ok(f.y<220);
  for(let i=0;i<600;i++)f.step(1/120,false);assert.equal(f.y,490);
});
