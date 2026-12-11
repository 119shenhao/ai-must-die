import test from 'node:test';
import assert from 'node:assert/strict';
import {Graybox} from '../.test-build/game/graybox.js';
import {drawGraybox} from '../.test-build/render/graybox.js';
import {drawRetro,drawRetroAircraft,drawRetroRobot,drawRetroObstacle} from '../.test-build/render/retro.js';
import {nearCameraView} from '../.test-build/render/camera.js';
function recorder(){
 const points=[];const r={points,near:true,rect(x,y,w,h){points.push([x,y],[x+w,y+h]);},
 line(x,y,xx,yy,w){const d=Math.hypot(xx-x,yy-y);if(d<1e-6)return;const a=-(yy-y)/d*w/2,b=(xx-x)/d*w/2;points.push([x+a,y+b],[x-a,y-b],[xx+a,yy+b],[xx-a,yy-b]);},
 polygon(p){points.push(...p);},begin(top,bottom){this.frame=[top,bottom];const c=nearCameraView(1170,540,top,bottom);this.viewWidth=c.width;this.viewLeft=c.left;this.viewTop=c.top;this.viewHeight=c.height;},end(){}};
 return r;
}
function bounds(r){return [Math.min(...r.points.map(p=>p[0])),Math.min(...r.points.map(p=>p[1])),Math.max(...r.points.map(p=>p[0])),Math.max(...r.points.map(p=>p[1]))];}
test('retro art stays in graybox world size',()=>{
 const a=recorder();drawRetroAircraft(a,100,220,false,0);
 assert.ok(bounds(a)[0]>=52&&bounds(a)[2]<=144&&bounds(a)[1]>=198&&bounds(a)[3]<=240);
 const b=recorder();drawRetroRobot(b,100,416,false);
 const [l,t,r,bt]=bounds(b);assert.ok(l>=72&&r<=128&&t>=404&&bt<=469);
});
test('retro obstacles stay inside original geometry',()=>{
 for(const kind of ['floor','ceiling']){const r=recorder();drawRetroObstacle(r,{id:0,x:285,y:480,w:54,h:220,kind});assert.deepEqual(bounds(r),[285,480,339,700]);}
});
test('same C simulation and camera framing for headless, graybox and retro',()=>{
 const a=new Graybox(165),b=new Graybox(165),c=new Graybox(165);
 for(let i=0;i<900;i++){const held=i%180<65;for(const g of [a,b,c])g.step(1/120,held);
 if(i%9===0){const r=recorder(),s=recorder();drawGraybox(r,b,.6);drawRetro(s,c,.6);assert.deepEqual(r.frame,s.frame);assert.equal(r.viewWidth,s.viewWidth);assert.equal(r.viewTop,s.viewTop);assert.ok(s.points.every(p=>p.every(Number.isFinite)));}}
 assert.deepEqual(a,b);assert.deepEqual(b,c);
});
