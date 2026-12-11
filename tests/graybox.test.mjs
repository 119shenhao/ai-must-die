import test from 'node:test';
import assert from 'node:assert/strict';
import {Graybox,visibleObstacles,routeLength} from '../.test-build/game/graybox.js';
test('graybox route repeats with stable unique obstacle IDs',()=>{
 const a=visibleObstacles(0),b=visibleObstacles(routeLength);
 assert.equal(a.length,b.length);
 assert.deepEqual(a.map(o=>[o.x,o.y,o.w,o.h]),b.map(o=>[o.x,o.y,o.w,o.h]));
 assert.notEqual(a[0].id,b[0].id);
});
test('graybox fixed-step flight and contacts reproduce, rope moves laterally',()=>{
 const a=new Graybox(),b=new Graybox();
 for(let i=0;i<120*30;i++){const held=i%300<110;a.step(1/120,held);b.step(1/120,held);}
 assert.equal(a.robotHits,b.robotHits);assert.equal(a.aircraftHits,b.aircraftHits);
 assert.ok(a.robotHits+a.aircraftHits>0);
 assert.ok(Math.abs(a.flight.rope.points.at(-1).x-a.flight.x)>1);
 assert.ok(a.flight.rope.points.every(p=>Number.isFinite(p.x)&&Number.isFinite(p.y)));
});

test('wide camera reveals upcoming obstacles without changing the simulation',()=>{
 const normal=visibleObstacles(0),wide=visibleObstacles(0,-232,1072);
 assert.equal(normal.length,1);assert.equal(wide.length,4);
 assert.deepEqual(wide.filter(o=>o.x<=412&&o.x+o.w>=-12),normal);
 assert.ok(visibleObstacles(1750,-232,1072).some(o=>o.id===6));
 const a=new Graybox(),b=new Graybox();
 for(let i=0;i<2400;i++){
  const held=i%300<110;
  a.step(1/120,held);b.step(1/120,held);
  visibleObstacles(b.flight.distance,-232,1072);
 }
 assert.deepEqual(a.flight,b.flight);
 assert.equal(a.robotHits,b.robotHits);assert.equal(a.aircraftHits,b.aircraftHits);
});
