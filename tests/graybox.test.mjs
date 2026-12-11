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
