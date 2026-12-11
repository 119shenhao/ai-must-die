import {Renderer} from './renderer.js';
import {Graybox,visibleObstacles} from '../game/graybox.js';
type C=readonly [number,number,number,number];
const dark:C=[.17,.18,.19,1],mid:C=[.42,.44,.46,1],light:C=[.78,.8,.82,1], white:C=[.92,.93,.94,1],accent:C=[.95,.63,.22,1],red:C=[.95,.32,.27,1];
export function drawGraybox(r:Renderer,g:Graybox,alpha:number){
 const f=g.flight,y=f.previousY+(f.y-f.previousY)*alpha;
 const pts=f.rope.points.map((p,i)=>({x:f.previousRope[i].x+(p.x-f.previousRope[i].x)*alpha,y:f.previousRope[i].y+(p.y-f.previousRope[i].y)*alpha}));
 const end=pts[pts.length-1];
 const rigTop=Math.min(y-20,end.y-12,...pts.map(p=>p.y));
 const rigBottom=Math.max(y+18,end.y+53,...pts.map(p=>p.y));
 r.begin(rigTop,rigBottom);
 const left=r.viewLeft,right=left+r.viewWidth;
 // Low-contrast parallax reference geometry, no production artwork.
 r.rect(left,r.viewTop,r.viewWidth,r.viewHeight,[.23,.25,.27,1]);
 for(let i=Math.floor(left/88)-1;i<Math.ceil(right/88)+2;i++){const x=i*88-(f.distance*.22)%88;r.rect(x,95,43,605,[.27,.29,.31,1]);r.rect(x+8,115,27,7,[.33,.35,.37,1]);}
 for(let i=Math.floor(left/94)-1;i<Math.ceil(right/94)+2;i++){const x=i*94-(f.distance*.5)%94;r.rect(x,620,62,80,[.31,.33,.35,1]);}
 r.rect(left,700,r.viewWidth,Math.max(20,r.viewTop+r.viewHeight-700),dark);r.line(left,700,right,700,2,mid);
 for(const o of visibleObstacles(f.distance,left-12,right+12)){
  r.rect(o.x,o.y,o.w,o.h,dark);r.rect(o.x+4,o.y,o.w-8,o.h,mid);
  const edge=o.kind==='floor'?o.y:o.y+o.h-12;
  r.rect(o.x,edge,o.w,12,light);
  for(let i=0;i<o.w-5;i+=10)r.line(o.x+i,edge+11,o.x+i+5,edge+1,3,dark);
  r.rect(o.x,edge+(o.kind==='floor'?-3:12),o.w,3,accent);
  // Mark upcoming obstacle tips that fall outside the close camera's vertical frame.
  if(r.near&&o.x+o.w>f.x){
   const tip=o.kind==='floor'?o.y:o.y+o.h, bottom=r.viewTop+r.viewHeight;
   if(tip<r.viewTop||tip>bottom){const marker=tip<r.viewTop?r.viewTop+8:bottom-12;
    r.rect(o.x,marker,o.w,4,accent);
    r.line(o.x+o.w/2-5,marker+(tip<r.viewTop?9:-5),o.x+o.w/2,marker+(tip<r.viewTop?4:0),2,accent);
    r.line(o.x+o.w/2,marker+(tip<r.viewTop?4:0),o.x+o.w/2+5,marker+(tip<r.viewTop?9:-5),2,accent);
   }
  }
 }

 for(let i=1;i<pts.length;i++)r.line(pts[i-1].x,pts[i-1].y,pts[i].x,pts[i].y,2,light);
 const x=f.x;
 r.line(x-29,y+18,x+25,y+18,3,light);r.line(x-17,y+10,x-17,y+18,3,mid);r.line(x+17,y+10,x+17,y+18,3,mid);
 r.line(x-22,y-1,x-45,y-7,9,mid);r.rect(x-47,y-19,6,22,light);
 r.rect(x-32,y-10,64,24,g.aircraftFlash>0?red:light);
 r.rect(x+6,y-8,23,15,dark);r.rect(x+10,y-5,8,8,mid);
 r.rect(x-3,y-20,6,10,mid);r.line(x-42,y-20,x+42,y-20,3,white);
 const p=pts[pts.length-1],c=g.robotFlash>0?accent:light;
 r.rect(p.x-15,p.y,30,35,c);r.rect(p.x-11,p.y-12,22,14,c);r.rect(p.x-9,p.y-8,18,3,dark);
 r.line(p.x-15,p.y+5,p.x-24,p.y+25,7,mid);r.line(p.x+15,p.y+5,p.x+24,p.y+25,7,mid);
 r.line(p.x-8,p.y+32,p.x-10,p.y+49,8,mid);r.line(p.x+8,p.y+32,p.x+10,p.y+49,8,mid);
 if(g.robotFlash>0){for(let i=0;i<8;i++){const a=i*Math.PI/4,rad=20+(1-g.robotFlash/.3)*20;r.line(p.x+Math.cos(a)*rad,p.y+15+Math.sin(a)*rad,p.x+Math.cos(a)*(rad+7),p.y+15+Math.sin(a)*(rad+7),2,accent);}}
 r.end();
}
