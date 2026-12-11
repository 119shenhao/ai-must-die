import {Rope} from '../physics/rope.js';
export class Flight {
  constructor(readonly scrollSpeed=110){}
  readonly x=100; y=220; vy=0; distance=0;
  rope=new Rope({x:this.x,y:this.y+16});
  previousY=this.y; previousRope=this.rope.points.map(p=>({x:p.x,y:p.y}));
  step(dt:number,held:boolean){
    this.previousY=this.y;this.previousRope.forEach((p,i)=>{p.x=this.rope.points[i].x;p.y=this.rope.points[i].y;});
    this.vy=Math.max(-250,Math.min(250,this.vy+(held?-480:390)*dt));
    this.y+=this.vy*dt;
    if(this.y<75||this.y>490){this.y=Math.max(75,Math.min(490,this.y));this.vy=0;}
    this.distance+=this.scrollSpeed*dt;
    this.rope.step({x:this.x,y:this.y+16},dt,-100);
  }
}
