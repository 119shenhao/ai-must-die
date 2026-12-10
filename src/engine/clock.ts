export class FixedClock {
  private accumulator=0;
  constructor(readonly step=1/120,readonly maxSteps=8) {}
  reset(){this.accumulator=0;}
  advance(seconds:number, update:(dt:number)=>void):number {
    this.accumulator+=Math.min(Math.max(seconds,0),this.step*this.maxSteps);
    let count=0;
    while(this.accumulator+1e-10>=this.step && count<this.maxSteps){
      update(this.step);this.accumulator=Math.max(0,this.accumulator-this.step);count++;
    }
    return Math.min(1,this.accumulator/this.step);
  }
}
