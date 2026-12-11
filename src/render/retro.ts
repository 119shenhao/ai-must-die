import type {Renderer} from './renderer.js';
import {visibleObstacles} from '../game/graybox.js';
import type {Graybox,Obstacle} from '../game/graybox.js';
type C=readonly [number,number,number,number];
type P=readonly [number,number];
const rgb=(n:number):C=>[(n>>16&255)/255,(n>>8&255)/255,(n&255)/255,1];
const ink=rgb(0x38382f),cream=rgb(0xf6e8c5),rust=rgb(0xc84d38),redDark=rgb(0x974233),
 mustard=rgb(0xe4b64f),steel=rgb(0x9ba99b),teal=rgb(0x548e83),glass=rgb(0x9ec6be),
 sky=rgb(0xd7e6ce),far=rgb(0xb6cdb2),middle=rgb(0x9ab9a3),land=rgb(0x8dac94),
 skin=rgb(0xeab481),black=rgb(0x414641),white=rgb(0xfff2d3),flash=rgb(0xfce17b);
function poly(r:Renderer,x:number,y:number,p:readonly P[],c:C){r.polygon(p.map(([a,b])=>[x+a,y+b] as const),c);}
function oval(r:Renderer,x:number,y:number,rx:number,ry:number,c:C,n=20){
 const p:P[]=[];for(let i=0;i<n;i++){const a=i*Math.PI*2/n;p.push([x+Math.cos(a)*rx,y+Math.sin(a)*ry]);}r.polygon(p,c);
}
function disk(r:Renderer,x:number,y:number,rx:number,ry:number,c:C,b=1.4){
 oval(r,x,y,rx,ry,ink);oval(r,x,y,Math.max(.1,rx-b),Math.max(.1,ry-b),c);
}
function panel(r:Renderer,x:number,y:number,w:number,h:number,c:C,b=1.7){
 r.rect(x,y,w,h,ink);r.rect(x+b,y+b,w-2*b,h-2*b,c);
}
function background(r:Renderer,d:number){
 const l=r.viewLeft,w=r.viewWidth,t=r.viewTop,h=r.viewHeight;
 r.rect(l,t,w,h,sky);
 // Restrained, printed-cartoon silhouettes, no foreground-looking background edges.
 oval(r,l+w*.69,93,70,70,cream,40);
 for(let i=Math.floor((l+d*.09)/230)-1;i<=Math.ceil((l+w+d*.09)/230)+1;i++){
  const x=i*230-d*.09;
  oval(r,x+33,112,34,12,cream);oval(r,x+60,105,27,17,cream);oval(r,x+88,114,32,10,cream);
  poly(r,x,350,[[0,200],[0,0],[80,-100],[160,5],[230,-65],[230,200]],far);
 }
 for(let i=Math.floor((l+d*.19)/250)-1;i<=Math.ceil((l+w+d*.19)/250)+1;i++){
  const x=i*250-d*.19;
  oval(r,x+28,615,105,130,middle);oval(r,x+160,610,122,155,middle);
  // Silhouette of a crooked radio factory; it never becomes a gameplay collider.
  r.rect(x+42,385,99,230,middle);
  poly(r,x+42,385,[[0,0],[22,-22],[41,0],[65,-25],[99,0]],middle);
  r.rect(x+60,330,18,64,middle);r.rect(x+57,325,24,8,middle);
  r.rect(x+107,310,16,83,middle);r.rect(x+104,306,22,8,middle);
  for(let j=0;j<3;j++)r.rect(x+54+j*25,413,11,24,far);
  r.rect(x+156,470,36,150,middle);
  r.line(x+174,470,x+174,432,3,middle);oval(r,x+174,431,9,5,middle);
 }
 r.rect(l,628,w,100,land);
 for(let i=Math.floor((l+d*.38)/120)-1;i<=Math.ceil((l+w+d*.38)/120)+1;i++){
  const x=i*120-d*.38;
  oval(r,x,649,49,23,land);r.line(x+15,671,x+28,665,2,teal);
 }
 r.rect(l,700,w,Math.max(20,t+h-700),ink);r.rect(l,702,w,8,teal);
}
// Every visible obstacle remains within its original rectangular geometry.
// Teeth are inset inside its contact edge rather than extending beyond it.
export function drawRetroObstacle(r:Renderer,o:Obstacle){
 const {x,y,w,h}=o, floor=o.kind==='floor',edge=floor?y:y+h-12;
 panel(r,x,y,w,h,teal,2);
 r.rect(x+5,y+15,7,Math.max(1,h-30),steel);
 r.rect(x+w-10,y+15,4,Math.max(1,h-30),redDark);
 const cy=y+h/2;
 panel(r,x+12,cy-19,w-24,38,cream,1.5);
 for(let j=0;j<3;j++)r.line(x+17,cy-11+j*8,x+w-17,cy-11+j*8,2,ink);
 r.rect(x,edge,w,12,ink);
 r.rect(x+2,edge+2,w-4,8,mustard);
 for(let i=3;i+8<w-2;i+=11)poly(r,x+i,edge+2,[[0,0],[4,0],[9,8],[5,8]],ink);
 const inner=floor?edge+12:edge-12;
 for(let i=5;i<w-5;i+=12){
  const a=floor?inner+10:inner+2,b=floor?inner+2:inner+10;
  poly(r,x+i,0,[[0,a],[5,b],[10,a]],ink);
 }
}
export function drawRetroAircraft(r:Renderer,x:number,y:number,hit:boolean,d:number){
 // Greybox silhouette: x-47..x+43.5, y-21.5..y+19.5.
 const shell=hit?flash:rust;
 r.line(x-27,y+18,x+25,y+18,3,ink);
 r.line(x-17,y+9,x-17,y+17,2.5,ink);r.line(x+17,y+9,x+17,y+17,2.5,ink);
 poly(r,x,y,[[-46,-7],[-46,-1],[-23,4],[-23,-5]],ink);
 poly(r,x,y,[[-44,-6],[-44,-2],[-25,2],[-25,-4]],shell);
 panel(r,x-47,y-19,6,22,mustard,1.2);
 disk(r,x-32,y-3,5,5,cream,1);
 r.line(x-35,y-6,x-29,y,1.2,ink);r.line(x-35,y,x-29,y-6,1.2,ink);
 poly(r,x,y,[[-32,-4],[-27,-10],[18,-10],[29,-6],[32,3],[25,12],[-24,14],[-32,6]],ink);
 poly(r,x,y,[[-30,-3],[-26,-8],[17,-8],[27,-5],[30,3],[24,10],[-23,12],[-30,5]],shell);
 r.rect(x-21,y-2,14,7,cream);r.line(x-19,y+1,x-9,y+1,1.8,ink);
 poly(r,x,y,[[3,-8],[18,-8],[27,-4],[29,3],[23,7],[3,7]],ink);
 poly(r,x,y,[[5,-6],[17,-6],[25,-3],[26,2],[22,5],[5,5]],glass);
 // Tiny original pilot: cream helmet, dark visor, brick-red scarf.
 oval(r,x+13,y-1,4.2,4.8,ink,12);oval(r,x+13,y-1,3.2,3.8,skin,12);
 r.rect(x+9.5,y-5,7,3,cream);r.rect(x+13,y-3,4.3,2,ink);
 r.line(x+10,y+3,x+17,y+4,2,rust);
 r.rect(x-3,y-19,6,9,ink);r.rect(x-2,y-18,4,7,mustard);
 const rotor=28+14*Math.abs(Math.cos(d*.22));
 r.line(x-rotor,y-20,x+rotor,y-20,3,ink);
 r.line(x-rotor+2,y-20,x+rotor-2,y-20,1.3,cream);
 disk(r,x,y+15,3,2,mustard,1);
}
export function drawRetroRobot(r:Renderer,x:number,y:number,hit:boolean){
 // Same part anchors and envelopes as the graybox (no larger sprite).
 const body=hit?flash:cream;
 const limb=(ax:number,ay:number,bx:number,by:number,w:number)=>{
  r.line(x+ax,y+ay,x+bx,y+by,w,ink);r.line(x+ax,y+ay,x+bx,y+by,w-2.6,steel);
 };
 limb(-15,5,-24,25,7);limb(15,5,24,25,7);
 limb(-8,32,-10,49,8);limb(8,32,10,49,8);
 disk(r,x-15,y+5,3.5,3.5,rust,1);disk(r,x+15,y+5,3.5,3.5,rust,1);
 disk(r,x-24,y+25,3.5,3.5,cream,1);disk(r,x+24,y+25,3.5,3.5,cream,1);
 // Asymmetric toaster body, one radio dial instead of generic humanoid face.
 poly(r,x,y,[[-15,0],[15,0],[13,29],[9,35],[-12,35],[-15,29]],ink);
 poly(r,x,y,[[-13,2],[13,2],[11,28],[8,33],[-10,33],[-13,28]],body);
 panel(r,x-8,y+6,16,12,teal,1);
 for(let i=0;i<3;i++)r.rect(x-5+i*4,y+9,2,5,mustard);
 disk(r,x-6,y+25,3,3,rust,1);
 r.rect(x+1,y+23,7,3,ink);
 panel(r,x-11,y-12,22,14,body,1.5);
 r.rect(x-8,y-9,13,7,black);
 if(hit){r.line(x-5,y-8,x+1,y-3,1.5,mustard);r.line(x+1,y-8,x-5,y-3,1.5,mustard);}
 else {oval(r,x-2,y-5.5,2.6,2.6,mustard,12);oval(r,x-1,y-5.5,1,1,ink,8);}
 r.rect(x+6,y-8,3,2,rust);r.rect(x+6,y-4,3,2,ink);
}
export function drawRetro(r:Renderer,g:Graybox,alpha:number){
 const f=g.flight,y=f.previousY+(f.y-f.previousY)*alpha;
 const pts=f.rope.points.map((p,i)=>({x:f.previousRope[i].x+(p.x-f.previousRope[i].x)*alpha,y:f.previousRope[i].y+(p.y-f.previousRope[i].y)*alpha}));
 const p=pts[pts.length-1],top=Math.min(y-20,p.y-12,...pts.map(q=>q.y)),bottom=Math.max(y+18,p.y+53,...pts.map(q=>q.y));
 r.begin(top,bottom);
 background(r,f.distance);
 for(const o of visibleObstacles(f.distance,r.viewLeft-12,r.viewLeft+r.viewWidth+12)){
  drawRetroObstacle(r,o);
  const tip=o.kind==='floor'?o.y:o.y+o.h,lower=r.viewTop+r.viewHeight;
  if(o.x+o.w>f.x&&(tip<r.viewTop||tip>lower)){
   const marker=tip<r.viewTop?r.viewTop+8:lower-12;
   r.rect(o.x,marker,o.w,4,rust);
   poly(r,o.x+o.w/2,marker,tip<r.viewTop?[[-5,9],[0,4],[5,9]]:[[-5,-5],[0,0],[5,-5]],rust);
  }
 }
 for(let i=1;i<pts.length;i++){
  const a=pts[i-1],b=pts[i];r.line(a.x,a.y,b.x,b.y,2,ink);
  if(i%2===0)r.line(a.x,a.y,b.x,b.y,1,mustard);
 }
 drawRetroAircraft(r,f.x,y,g.aircraftFlash>0,f.distance);
 drawRetroRobot(r,p.x,p.y,g.robotFlash>0);
 if(g.robotFlash>0){for(let i=0;i<8;i++){const a=i*Math.PI/4,rad=20+(1-g.robotFlash/.3)*20;r.line(p.x+Math.cos(a)*rad,p.y+15+Math.sin(a)*rad,p.x+Math.cos(a)*(rad+7),p.y+15+Math.sin(a)*(rad+7),2,mustard);}}
 r.end();
}
