export class PointerInput {
  held=false; private active:number|null=null;
  constructor(canvas:HTMLCanvasElement){
    canvas.addEventListener('pointerdown',e=>{if(this.active!==null||e.button!==0)return;this.active=e.pointerId;this.held=true;canvas.setPointerCapture(e.pointerId);});
    const end=(e:PointerEvent)=>{if(e.pointerId===this.active)this.clear();};
    canvas.addEventListener('pointerup',end);canvas.addEventListener('pointercancel',end);canvas.addEventListener('lostpointercapture',end);
    window.addEventListener('blur',()=>this.clear());
    document.addEventListener('visibilitychange',()=>this.clear());
    window.addEventListener('keydown',e=>{if(e.code==='Space'&&e.target===document.body){e.preventDefault();this.held=true;}});
    window.addEventListener('keyup',e=>{if(e.code==='Space')this.clear();});
  }
  clear(){this.held=false;this.active=null;}
}
