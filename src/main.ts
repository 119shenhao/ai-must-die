import './style.css';
import {FixedClock} from './engine/clock.js';
import {Renderer} from './render/renderer.js';
import {Flight} from './game/flight.js';
import {PointerInput} from './input/pointer.js';
import {AudioSystem} from './audio/audio.js';
import {webPlatform} from './platform/platform.js';
const canvas=document.querySelector<HTMLCanvasElement>('#game')!;
const status=document.querySelector<HTMLElement>('#status')!;
const input=new PointerInput(canvas),audio=new AudioSystem(),clock=new FixedClock();
let flight=new Flight(),renderer:Renderer|undefined,raf=0,last=0;
function stop(){cancelAnimationFrame(raf);raf=0;last=0;clock.reset();input.clear();}
function init(){try{renderer=new Renderer(canvas);status.textContent='Hold to climb · Release to descend';start();}catch(e){renderer=undefined;status.textContent=String(e);}}
function start(){if(!raf&&renderer&&!document.hidden)raf=requestAnimationFrame(frame);}
function frame(now:number){
  raf=0;if(!renderer||document.hidden)return;
  const alpha=clock.advance(last?(now-last)/1000:0,dt=>flight.step(dt,input.held));last=now;
  const r=renderer,y=flight.previousY+(flight.y-flight.previousY)*alpha;
  r.begin();
  for(let i=0;i<9;i++){const x=i*58-flight.distance%58;r.rect(x,610,30,110,[.12,.19,.24,1]);}
  r.rect(0,700,400,20,[.25,.32,.36,1]);
  const pts=flight.rope.points.map((p,i)=>({x:flight.previousRope[i].x+(p.x-flight.previousRope[i].x)*alpha,y:flight.previousRope[i].y+(p.y-flight.previousRope[i].y)*alpha}));
  for(let i=1;i<pts.length;i++)r.line(pts[i-1].x,pts[i-1].y,pts[i].x,pts[i].y,2,[.72,.79,.83,1]);
  r.rect(flight.x-32,y-10,64,24,[.32,.65,.73,1]);r.rect(flight.x+8,y-8,20,17,[.09,.24,.32,1]);r.rect(flight.x-42,y-20,84,3,[.8,.86,.91,1]);r.rect(flight.x-3,y-20,6,10,[.5,.6,.65,1]);
  const p=pts[pts.length-1];r.rect(p.x-15,p.y,30,35,[.61,.67,.72,1]);r.rect(p.x-11,p.y-12,22,14,[.82,.87,.89,1]);r.rect(p.x-9,p.y-8,18,3,[1,.34,.17,1]);
  r.line(p.x-15,p.y+5,p.x-24,p.y+25,7,[.48,.54,.6,1]);r.line(p.x+15,p.y+5,p.x+24,p.y+25,7,[.48,.54,.6,1]);r.line(p.x-8,p.y+32,p.x-10,p.y+49,8,[.48,.54,.6,1]);r.line(p.x+8,p.y+32,p.x+10,p.y+49,8,[.48,.54,.6,1]);
  r.end();start();
}
canvas.addEventListener('pointerdown',()=>{void audio.unlock().catch(()=>{});});
canvas.addEventListener('webglcontextlost',e=>{e.preventDefault();stop();renderer=undefined;status.textContent='Graphics context lost';});
canvas.addEventListener('webglcontextrestored',()=>init());
document.addEventListener('visibilitychange',()=>{if(document.hidden){stop();void audio.suspend().catch(()=>{});}else start();});
document.querySelector('#reset')!.addEventListener('click',()=>{flight=new Flight();clock.reset();input.clear();webPlatform.save('prototype-reset','1');});
init();
