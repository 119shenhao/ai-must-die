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

import {cameraView} from '../.test-build/render/camera.js';
test('adaptive camera fills different aspect ratios at uniform scale',()=>{
 for(const [w,h] of [[1280,720],[926,428],[844,390],[1024,768],[2400,1080],[1,1]]){
  const c=cameraView(true,w,h);
  assert.ok(Math.abs(c.width/720-w/h)<1e-9);
  assert.ok(Math.abs((100-c.left)/c.width-.25)<1e-9);
  assert.ok(Number.isFinite(c.left));
 }
 assert.deepEqual(cameraView(false,926,428),{width:400,left:0});
 assert.deepEqual(cameraView(true,0,0),{width:1280,left:-220});
});
test('very wide camera includes obstacles over multiple route cycles',()=>{
 const o=visibleObstacles(0,-1000,5000);
 assert.ok(o.some(x=>x.id===16));
 assert.equal(new Set(o.map(x=>x.id)).size,o.length);
});

import {nearCameraView} from '../.test-build/render/camera.js';
test('near camera keeps the rig framed and preserves uniform scale',()=>{
 for(const [w,h] of [[926,428],[1280,720],[1024,768]]){
  for(const [top,bottom] of [[55,320],[200,465],[470,750]]){
   const c=nearCameraView(w,h,top,bottom);
   assert.ok(Math.abs(c.width/c.height-w/h)<1e-9);
   assert.ok(Math.abs((100-c.left)/c.width-.25)<1e-9);
   assert.ok(c.top<=top);assert.ok(c.top+c.height>=bottom);
  }
 }
 const c=nearCameraView(926,428,200,465);
 assert.ok(c.width*.75/165>=5&&c.width*.75/165<=6);
});
test('near mode changes horizontal speed only, not vertical flight or rope',()=>{
 const a=new Graybox(),b=new Graybox(165);
 for(let i=0;i<1200;i++){const held=i%300<110;a.step(1/120,held);b.step(1/120,held);}
 assert.ok(Math.abs(a.flight.distance-1100)<1e-6);
 assert.ok(Math.abs(b.flight.distance-1650)<1e-6);
 assert.equal(a.flight.y,b.flight.y);assert.equal(a.flight.vy,b.flight.vy);
 assert.deepEqual(a.flight.rope.points,b.flight.rope.points);
});
