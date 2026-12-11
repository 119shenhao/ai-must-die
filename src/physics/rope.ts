export interface Point {x:number;y:number}
interface Particle extends Point {px:number;py:number}
export class Rope {
  readonly points:Particle[];
  constructor(anchor:Point,readonly segments=12,readonly length=180){
    if(segments<1||length<=0)throw new Error('Invalid rope dimensions');
    this.points=Array.from({length:segments+1},(_,i)=>({x:anchor.x,y:anchor.y+i*length/segments,px:anchor.x,py:anchor.y+i*length/segments}));
  }
  step(anchor:Point,dt:number,horizontalAcceleration=0){
    const p=this.points; const rest=this.length/this.segments;
    p[0].x=anchor.x;p[0].y=anchor.y;p[0].px=anchor.x;p[0].py=anchor.y;
    for(let i=1;i<p.length;i++){
      const a=p[i],vx=(a.x-a.px)*0.995,vy=(a.y-a.py)*0.995;
      a.px=a.x;a.py=a.y;a.x+=vx+horizontalAcceleration*dt*dt;a.y+=vy+700*dt*dt;
    }
    for(let iter=0;iter<20;iter++)for(let i=0;i<this.segments;i++){
      const a=p[i],b=p[i+1],dx=b.x-a.x,dy=b.y-a.y,d=Math.hypot(dx,dy);
      if(d<1e-8)continue;
      const c=(d-rest)/d,wa=i===0?0:0.5,wb=1-wa;
      a.x+=dx*c*wa;a.y+=dy*c*wa;b.x-=dx*c*wb;b.y-=dy*c*wb;
    }
  }
}
