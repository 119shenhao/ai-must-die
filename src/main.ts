import './style.css';
import {FixedClock} from './engine/clock.js';
import {Renderer} from './render/renderer.js';
import {Graybox} from './game/graybox.js';
import {drawGraybox} from './render/graybox.js';
import {drawRetro} from './render/retro.js';
import {PointerInput} from './input/pointer.js';
import {AudioSystem} from './audio/audio.js';
const view=new URLSearchParams(location.search).get('view');
const retro=new URLSearchParams(location.search).get('art')==='retro';
const near=view==='near'||retro;
const landscape=view==='landscape'||near;
const scrollSpeed=near?165:110;
document.documentElement.classList.toggle('landscape',landscape);
document.documentElement.classList.toggle('retro',retro);
if(landscape){
 document.title=near?'AI Must Die | Near Graybox':'AI Must Die | Landscape Graybox';
 document.querySelector('header small')!.textContent=retro?'RETRO LAB / ART TEST':near?'LANDSCAPE · NEAR VIEW':'LANDSCAPE · ADAPTIVE VIEW';
}
const canvas=document.querySelector<HTMLCanvasElement>('#game')!;
const status=document.querySelector<HTMLElement>('#status')!;
const stats=document.querySelector<HTMLElement>('#stats')!;
const pause=document.querySelector<HTMLButtonElement>('#pause')!;
const input=new PointerInput(canvas),audio=new AudioSystem(),clock=new FixedClock();
let game=new Graybox(scrollSpeed),renderer:Renderer|undefined,raf=0,last=0,started=false,paused=false;
function stop(){cancelAnimationFrame(raf);raf=0;last=0;clock.reset();input.clear();}
function init(){try{renderer=new Renderer(canvas,landscape,near);status.textContent='Hold to climb · Release to descend';start();}catch(e){renderer=undefined;status.textContent=String(e);}}
function start(){if(!raf&&renderer&&!document.hidden)raf=requestAnimationFrame(frame);}
function frame(now:number){
 raf=0;if(!renderer||document.hidden)return;
 const alpha=started&&!paused?clock.advance(last?(now-last)/1000:0,dt=>game.step(dt,input.held)):1;last=now;
 (retro?drawRetro:drawGraybox)(renderer,game,alpha);
 stats.textContent='Robot '+game.robotHits+'  |  Helicopter '+game.aircraftHits;
 start();
}
function activate(){if(!paused)started=true;void audio.unlock().catch(()=>{});}
canvas.addEventListener('pointerdown',activate);
window.addEventListener('keydown',e=>{if(e.code==='Space'&&e.target===document.body)activate();});
canvas.addEventListener('webglcontextlost',e=>{e.preventDefault();stop();renderer=undefined;status.textContent='Graphics context lost';});
canvas.addEventListener('webglcontextrestored',()=>init());
document.addEventListener('visibilitychange',()=>{if(document.hidden){stop();void audio.suspend().catch(()=>{});}else start();});
document.querySelector('#reset')!.addEventListener('click',()=>{game=new Graybox(scrollSpeed);started=false;paused=false;pause.textContent='Ⅱ';last=0;clock.reset();input.clear();});
pause.addEventListener('click',()=>{paused=!paused;pause.textContent=paused?'▶':'Ⅱ';last=0;clock.reset();input.clear();});
init();
