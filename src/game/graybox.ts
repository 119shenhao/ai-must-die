import {Flight} from './flight.js';
export interface Obstacle {id:number;x:number;y:number;w:number;h:number;kind:'floor'|'ceiling'}
const route=[
 {x:285,y:480,w:54,h:220,kind:'floor'},
 {x:540,y:0,w:58,h:165,kind:'ceiling'},
 {x:770,y:410,w:52,h:290,kind:'floor'},
 {x:1010,y:0,w:60,h:235,kind:'ceiling'},
 {x:1260,y:520,w:68,h:180,kind:'floor'},
 {x:1510,y:0,w:48,h:130,kind:'ceiling'}
] as const;
export const routeLength=1800;
export function visibleObstacles(distance:number,minX=-12,maxX=412):Obstacle[]{
 const first=Math.max(0,Math.floor((distance+minX)/routeLength)-1),last=Math.floor((distance+maxX)/routeLength)+1,result:Obstacle[]=[];
 for(let c=first;c<=last;c++){route.forEach((o,i)=>{
 const x=o.x+c*routeLength-distance;
 if(x+o.w>=minX&&x<=maxX)result.push({...o,x,id:c*route.length+i});
 });}return result;
}
function overlap(x:number,y:number,w:number,h:number,o:Obstacle){return x<o.x+o.w&&x+w>o.x&&y<o.y+o.h&&y+h>o.y;}
export class Graybox {
 readonly flight:Flight;
 constructor(scrollSpeed=110){this.flight=new Flight(scrollSpeed);}
 robotHits=0; aircraftHits=0; robotFlash=0; aircraftFlash=0;
 private seenRobot=new Set<number>();private seenAircraft=new Set<number>();
 step(dt:number,held:boolean){
  this.flight.step(dt,held);
  this.robotFlash=Math.max(0,this.robotFlash-dt);this.aircraftFlash=Math.max(0,this.aircraftFlash-dt);
  const f=this.flight,p=f.rope.points[f.rope.points.length-1];
  for(const o of visibleObstacles(f.distance)){
   if(overlap(f.x-32,f.y-10,64,24,o)&&!this.seenAircraft.has(o.id)){this.seenAircraft.add(o.id);this.aircraftHits++;this.aircraftFlash=.3;}
   if(overlap(p.x-24,p.y-12,48,61,o)&&!this.seenRobot.has(o.id)){this.seenRobot.add(o.id);this.robotHits++;this.robotFlash=.3;}
  }
  const cutoff=(Math.floor(f.distance/routeLength)-1)*route.length;
  for(const s of [this.seenAircraft,this.seenRobot])for(const id of s)if(id<cutoff)s.delete(id);
 }
}
